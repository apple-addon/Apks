package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.C8538o;
import ai.C8540q;
import ai.C8541r;
import android.os.Looper;
import android.os.OperationCanceledException;
import bi.C10075n;
import bi.C10085x;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackInitiationMode;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p149Gj.C1725p;
import p198J6.RunnableC2839i;
import p292Nj.AbstractC4106i0;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.C4125s;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4123r;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.C4686l;
import p334Pj.InterfaceC4682h;
import p436Uj.C6877d;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001hB)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ3\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\u001f\u0010#J\u0019\u0010%\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010,J\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020\u001aH\u0016¢\u0006\u0004\b2\u0010\u001cJ\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u0010\u001cJ\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u0010/J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u0002092\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b@\u0010>J!\u0010A\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bA\u0010>J\u0017\u0010D\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bF\u0010&J\u0017\u0010H\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\bH\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010IR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020B0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010T\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010V\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010UR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000b0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010g¨\u0006i"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "requestExecutor", "", "leaseExpirationBufferSeconds", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;)V", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;", "listener", "", "addListener", "(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V", "removeListener", "", PlayerConstants.KEY_ITEMID, "", "playbackQueryParams", "", "desiredFlavorTypes", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "requestAsset", "(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "", "shouldForceLeaseAcquisition", "()Z", "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;", "playbackInitiationMode", "setPlaybackInitiationMode", "(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "mediaItem", "(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V", "storeId", "requestLeaseAwait", "(Ljava/lang/String;)Z", "Ljava/lang/Runnable;", "runnable", "requestLeaseAsync", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "resetPlaybackInitiationMode", "()V", "refreshAutomatically", "refreshLeaseAutomatically", "(Z)V", "cancelPendingAssetRequests", "endLease", "isCurrentLeaseExpired", "getCurrentLeaseInformation", "()Ljava/lang/String;", "release", "isLeaseInProgress", "inProgress", "setLeaseInProgress", "", "errorCode", "onLeaseEnded", "(I)V", "onError", "(ILjava/lang/String;)V", "failureType", "notifyLeaseErrorCondition", "notifyLeaseEnded", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "operation", "tryQueue", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z", "requestLease", "acquisition", "notifyLeaseAcquisitionState", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "Ljava/lang/Double;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "released", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LPj/h;", "operations", "LPj/h;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "forwardingLeaseExecutor", "Ljava/util/concurrent/ExecutorService;", "leaseExecutor", "LNj/i0;", "leaseDispatcher", "LNj/i0;", "LNj/D;", "leaseExceptionHandler", "LNj/D;", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "session", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "", "listeners", "Ljava/util/Set;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackLeaseManagerImpl implements PlaybackLeaseManager, IPlaybackLeaseSession.Listener {
    private static final String TAG = "SVPlaybackLeaseManager";
    private final ExecutorService forwardingLeaseExecutor;
    private final AbstractC4106i0 leaseDispatcher;
    private final InterfaceC4046D leaseExceptionHandler;
    private final ExecutorService leaseExecutor;
    private final Double leaseExpirationBufferSeconds;
    private final Set<PlaybackLeaseManager.Listener> listeners;
    private final InterfaceC4682h<LeaseOperation> operations;
    private final AtomicReference<PlaybackInitiationMode> playbackInitiationMode;
    private final MediaPlayerContext playerContext;
    private final AtomicBoolean released;
    private final LeaseRequestExecutor requestExecutor;
    private final InterfaceC4052G scope;
    private final IPlaybackLeaseSession session;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1", m24904f = "PlaybackLeaseManagerImpl.kt", m24905l = {C13449BR.secondarySubtitle}, m24906m = "invokeSuspend")
    public static final class C135101 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {
        final /* synthetic */ InterfaceC4123r<String> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135101(InterfaceC4123r<String> interfaceC4123r, Continuation<? super C135101> continuation) {
            super(2, continuation);
            this.$result = interfaceC4123r;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135101(this.$result, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C135101) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4123r<String> interfaceC4123r = this.$result;
                    this.label = 1;
                    obj = interfaceC4123r.mo6171l(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return (String) obj;
            } catch (CancellationException unused) {
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1", m24904f = "PlaybackLeaseManagerImpl.kt", m24905l = {C13449BR.progress}, m24906m = "invokeSuspend")
    public static final class C135111 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
        final /* synthetic */ InterfaceC4123r<Boolean> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135111(InterfaceC4123r<Boolean> interfaceC4123r, Continuation<? super C135111> continuation) {
            super(2, continuation);
            this.$result = interfaceC4123r;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135111(this.$result, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C135111) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            boolean zBooleanValue = true;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4123r<Boolean> interfaceC4123r = this.$result;
                    this.label = 1;
                    obj = interfaceC4123r.mo6171l(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
            } catch (CancellationException unused) {
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/model/MediaAssetInfo;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1", m24904f = "PlaybackLeaseManagerImpl.kt", m24905l = {C13449BR.icon}, m24906m = "invokeSuspend")
    public static final class C135121 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaAssetInfo>, Object> {
        final /* synthetic */ InterfaceC4123r<C8540q<MediaAssetInfo>> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135121(InterfaceC4123r<C8540q<MediaAssetInfo>> interfaceC4123r, Continuation<? super C135121> continuation) {
            super(2, continuation);
            this.$result = interfaceC4123r;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135121(this.$result, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaAssetInfo> continuation) {
            return ((C135121) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4123r<C8540q<MediaAssetInfo>> interfaceC4123r = this.$result;
                    this.label = 1;
                    obj = interfaceC4123r.mo6171l(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                Object obj2 = ((C8540q) obj).f29525a;
                C8541r.m11034b(obj2);
                return (MediaAssetInfo) obj2;
            } catch (CancellationException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1", m24904f = "PlaybackLeaseManagerImpl.kt", m24905l = {C13449BR.margin}, m24906m = "invokeSuspend")
    public static final class C135131 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
        final /* synthetic */ InterfaceC4123r<Boolean> $result;
        final /* synthetic */ String $storeId;
        int label;
        final /* synthetic */ PlaybackLeaseManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135131(String str, InterfaceC4123r<Boolean> interfaceC4123r, PlaybackLeaseManagerImpl playbackLeaseManagerImpl, Continuation<? super C135131> continuation) {
            super(2, continuation);
            this.$storeId = str;
            this.$result = interfaceC4123r;
            this.this$0 = playbackLeaseManagerImpl;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135131(this.$storeId, this.$result, this.this$0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C135131) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            boolean z10 = false;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4123r<Boolean> interfaceC4123r = this.$result;
                    this.label = 1;
                    obj = interfaceC4123r.mo6171l(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                PlaybackStoreConfigurationImpl.INSTANCE.getInstance().fairplaySubscriptionStatus();
                this.this$0.notifyLeaseAcquisitionState(zBooleanValue);
                z10 = zBooleanValue;
            } catch (CancellationException unused) {
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackLeaseManagerImpl(MediaPlayerContext playerContext) {
        this(playerContext, null, null, 6, null);
        C19981l.m26525g(playerContext, "playerContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread forwardingLeaseExecutor$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "Forwarding-LeaseManager-Worker");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread leaseExecutor$lambda$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "LeaseManager-Worker");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyLeaseAcquisitionState(boolean acquisition) {
        if (acquisition) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((PlaybackLeaseManager.Listener) it.next()).onLeaseAcquired();
            }
        }
    }

    private final boolean requestLease(String storeId) throws NetworkConnectionDeniedException {
        Objects.toString(this.playbackInitiationMode.get());
        if (this.playbackInitiationMode.get() == PlaybackInitiationMode.PLAYER_RESTORATION) {
            return false;
        }
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            throw new NetworkConnectionDeniedException();
        }
        boolean zShouldForceLeaseAcquisition = shouldForceLeaseAcquisition();
        resetPlaybackInitiationMode();
        C4125s c4125s = new C4125s();
        if (!tryQueue(new LeaseOperation.RequestLease(zShouldForceLeaseAcquisition, c4125s))) {
            return false;
        }
        try {
            return ((Boolean) C4101g.m6222d(C18311f.f58862a, new C135131(storeId, c4125s, this, null))).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLeaseAsync$lambda$5(String str, PlaybackLeaseManagerImpl playbackLeaseManagerImpl, Runnable runnable) {
        try {
            playbackLeaseManagerImpl.requestLease(str);
            if (runnable != null) {
                runnable.run();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final boolean tryQueue(LeaseOperation operation) {
        return !(this.operations.mo6950e(operation) instanceof C4686l.b);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void addListener(PlaybackLeaseManager.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void cancelPendingAssetRequests() {
        this.session.cancelAllAssetRequests();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void endLease() {
        this.operations.mo6950e(LeaseOperation.EndLease.INSTANCE);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public String getCurrentLeaseInformation() {
        C4125s c4125s = new C4125s();
        if (!tryQueue(new LeaseOperation.GetLeaseInfo(c4125s))) {
            return "";
        }
        try {
            return (String) C4101g.m6222d(C18311f.f58862a, new C135101(c4125s, null));
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean isCurrentLeaseExpired() {
        C4125s c4125s = new C4125s();
        if (!tryQueue(new LeaseOperation.IsLeaseExpired(c4125s))) {
            return true;
        }
        try {
            return ((Boolean) C4101g.m6222d(C18311f.f58862a, new C135111(c4125s, null))).booleanValue();
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean isLeaseInProgress() {
        throw new C8538o("An operation is not implemented: Not Implemented");
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void notifyLeaseEnded(int errorCode, String itemId) {
        onLeaseEnded(errorCode);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void notifyLeaseErrorCondition(int failureType, String itemId) {
        int i10;
        if (failureType == -3) {
            i10 = 6;
        } else if (failureType == -2) {
            i10 = 3;
        } else if (failureType == -1) {
            i10 = 2;
        } else if (failureType == 2002 || failureType == 2034) {
            i10 = 8;
        } else if (failureType != 3063) {
            i10 = failureType != 3770 ? 1 : 7;
        } else {
            i10 = 5;
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((PlaybackLeaseManager.Listener) it.next()).onLeaseErrorCondition(i10, "reportingErrorCode: " + i10 + ", itemId: " + itemId);
        }
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener
    public void onError(int errorCode, String itemId) {
        notifyLeaseErrorCondition(errorCode, itemId);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener
    public void onLeaseEnded(int errorCode) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((PlaybackLeaseManager.Listener) it.next()).onLeaseErrorCondition(4, "");
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void refreshLeaseAutomatically(boolean refreshAutomatically) {
        this.operations.mo6950e(new LeaseOperation.SetAutoRefresh(refreshAutomatically));
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void release() {
        if (this.released.getAndSet(true)) {
            return;
        }
        this.operations.mo6941H(null);
        this.listeners.clear();
        this.session.release();
        C4054H.m6145d(this.scope, null);
        this.leaseExecutor.shutdown();
        this.forwardingLeaseExecutor.shutdown();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void removeListener(PlaybackLeaseManager.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public MediaAssetInfo requestAsset(long itemId, String playbackQueryParams, String[] desiredFlavorTypes) throws NetworkConnectionDeniedException, ErrorConditionException {
        if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            throw new NetworkConnectionDeniedException();
        }
        boolean zShouldForceLeaseAcquisition = shouldForceLeaseAcquisition();
        C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper());
        long nextSequence = this.session.getNextSequence();
        C4125s c4125s = new C4125s();
        if (tryQueue(new LeaseOperation.RequestAsset(itemId, desiredFlavorTypes != null ? C10075n.m14379m0(desiredFlavorTypes) : C10085x.f36819a, zShouldForceLeaseAcquisition, c4125s, nextSequence, playbackQueryParams))) {
            try {
                return (MediaAssetInfo) C4101g.m6222d(C18311f.f58862a, new C135121(c4125s, null));
            } catch (InterruptedException unused) {
                throw new OperationCanceledException(C0496J.m865b(itemId, "Asset request interrupted for item: "));
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void requestLeaseAsync(String storeId, Runnable runnable) {
        Objects.toString(this.forwardingLeaseExecutor);
        this.forwardingLeaseExecutor.submit(new RunnableC2839i(storeId, this, runnable, 1));
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean requestLeaseAwait(String storeId) {
        return requestLease(storeId);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void resetPlaybackInitiationMode() {
        this.playbackInitiationMode.set(PlaybackInitiationMode.PLAYER);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void setLeaseInProgress(boolean inProgress) {
        throw new C8538o("An operation is not implemented: Not Implemented");
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void setPlaybackInitiationMode(PlaybackInitiationMode playbackInitiationMode) {
        C19981l.m26525g(playbackInitiationMode, "playbackInitiationMode");
        if (playbackInitiationMode == PlaybackInitiationMode.PLAYER) {
            throw new IllegalArgumentException("Not allowed to set this value. You should only set user initiated values");
        }
        this.playbackInitiationMode.set(playbackInitiationMode);
        if (playbackInitiationMode == PlaybackInitiationMode.USER_TAP_PLAY) {
            requestLeaseAsync(null, null);
        } else {
            playbackInitiationMode.toString();
        }
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean shouldForceLeaseAcquisition() {
        return this.playbackInitiationMode.get().isUserInitiated();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackLeaseManagerImpl(MediaPlayerContext playerContext, LeaseRequestExecutor leaseRequestExecutor) {
        this(playerContext, leaseRequestExecutor, null, 4, null);
        C19981l.m26525g(playerContext, "playerContext");
    }

    public PlaybackLeaseManagerImpl(MediaPlayerContext playerContext, LeaseRequestExecutor leaseRequestExecutor, Double d10) {
        C19981l.m26525g(playerContext, "playerContext");
        this.playerContext = playerContext;
        this.requestExecutor = leaseRequestExecutor;
        this.leaseExpirationBufferSeconds = d10;
        this.released = new AtomicBoolean(false);
        C4677c c4677cM6971a = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);
        this.operations = c4677cM6971a;
        this.forwardingLeaseExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC13523a());
        ExecutorService leaseExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC13524b());
        this.leaseExecutor = leaseExecutor;
        C19981l.m26524f(leaseExecutor, "leaseExecutor");
        C4108j0 c4108j0 = new C4108j0(leaseExecutor);
        this.leaseDispatcher = c4108j0;
        C13514x38d0eca4 c13514x38d0eca4 = new C13514x38d0eca4(InterfaceC4046D.a.f13735a);
        this.leaseExceptionHandler = c13514x38d0eca4;
        C6877d c6877dM6142a = C4054H.m6142a(c4108j0.plus(C1725p.m2943c()).plus(c13514x38d0eca4));
        this.scope = c6877dM6142a;
        PlaybackLeaseSessionImpl playbackLeaseSessionImpl = new PlaybackLeaseSessionImpl(c4677cM6971a, c6877dM6142a, leaseRequestExecutor == null ? LeaseRequestExecutorFactory.INSTANCE.create() : leaseRequestExecutor, d10 != null ? d10.doubleValue() : 90.0d);
        this.session = playbackLeaseSessionImpl;
        this.listeners = new LinkedHashSet();
        this.playbackInitiationMode = new AtomicReference<>(PlaybackInitiationMode.PLAYER);
        playbackLeaseSessionImpl.addListener(this);
        playbackLeaseSessionImpl.start();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void setPlaybackInitiationMode(PlaybackInitiationMode playbackInitiationMode, PlayerMediaItem mediaItem) {
        C19981l.m26525g(playbackInitiationMode, "playbackInitiationMode");
        if ((mediaItem == null || !mediaItem.isLiveRadio()) && this.playerContext.shouldUseLeaseForSubscriptionPlayback()) {
            setPlaybackInitiationMode(playbackInitiationMode);
            return;
        }
        if (mediaItem != null) {
            mediaItem.isLiveRadio();
        }
        this.playerContext.shouldUseLeaseForSubscriptionPlayback();
        playbackInitiationMode.toString();
    }

    public /* synthetic */ PlaybackLeaseManagerImpl(MediaPlayerContext mediaPlayerContext, LeaseRequestExecutor leaseRequestExecutor, Double d10, int i10, C19976g c19976g) {
        this(mediaPlayerContext, (i10 & 2) != 0 ? null : leaseRequestExecutor, (i10 & 4) != 0 ? null : d10);
    }
}
