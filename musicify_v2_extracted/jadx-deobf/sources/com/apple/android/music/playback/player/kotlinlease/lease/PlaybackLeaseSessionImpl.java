package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.C8540q;
import ai.C8541r;
import android.os.OperationCanceledException;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.InvalidAssetException;
import com.apple.android.music.playback.model.InvalidAssetFlavorListException;
import com.apple.android.music.playback.model.InvalidAssetSongListException;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p195J3.C2446B;
import p292Nj.C4075S;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4123r;
import p292Nj.InterfaceC4124r0;
import p334Pj.InterfaceC4682h;
import p603dc.C18088c;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J \u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010!J \u0010$\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b#\u0010!J \u0010&\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b%\u0010!J\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\u000fJ\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010\u000fJ\u0010\u00100\u001a\u00020\rH\u0082@¢\u0006\u0004\b0\u00101J\u0018\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b4\u00105J!\u00109\u001a\u0004\u0018\u0001082\u0006\u00103\u001a\u0002022\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020;2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b?\u0010@J\u0018\u0010B\u001a\u00020\r2\u0006\u00103\u001a\u00020AH\u0082@¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\rH\u0082@¢\u0006\u0004\bD\u00101J\u0017\u0010F\u001a\u00020\r2\u0006\u0010E\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u0010\u0015J\u000f\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\bG\u0010\u000fJ\u000f\u0010H\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010\u000fJ\u000f\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bI\u0010\u000fJ\u000f\u0010J\u001a\u00020\u0010H\u0002¢\u0006\u0004\bJ\u0010\u0012J\u000f\u0010K\u001a\u00020,H\u0002¢\u0006\u0004\bK\u0010.J.\u0010P\u001a\u00020\u001f2\b\u0010L\u001a\u0004\u0018\u00010)2\u0006\u0010N\u001a\u00020M2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010,H\u0082@¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010R\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010TJ\u000f\u0010W\u001a\u00020\rH\u0002¢\u0006\u0004\bW\u0010\u000fJ\u0018\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u001fH\u0082@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010[\u001a\u0002082\u0006\u0010L\u001a\u00020)2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010_\u001a\u0002082\u0006\u0010L\u001a\u00020)2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\ba\u0010bJ#\u0010f\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00032\n\u0010e\u001a\u00060cj\u0002`dH\u0002¢\u0006\u0004\bf\u0010gR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010hR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010iR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010jR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010kR\u0016\u0010l\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010mR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010t\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010mR\"\u0010{\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b{\u0010m\u001a\u0004\b|\u0010+\"\u0004\b}\u0010~R\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "LPj/h;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "operations", "LNj/G;", "scope", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "requestExecutor", "", "leaseExpirationBufferSeconds", "<init>", "(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;D)V", "", TtmlNode.START, "()V", "", "refreshesAutomatically", "()Z", "value", "setRefreshesAutomatically", "(Z)V", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;", "listener", "addListener", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V", "removeListener", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "message", "LHj/a;", "timeout", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "getAsset-8Mi8wO0", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAsset", "beginLease-8Mi8wO0", "beginLease", "refreshLease-8Mi8wO0", "refreshLease", "endLease", "cancelAllAssetRequests", "", "getNextSequence", "()J", "", "getCurrentLeaseInformation", "()Ljava/lang/String;", "release", "processOperations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "op", "handleRequestAsset", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "playbackItem", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "resolveMediaAsset", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "error", "handleAssetError", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V", "playbackItemHasHlsAsset", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Z", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "handleRequestLease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRefreshNow", "enabled", "handleSetAutoRefresh", "handleEndLease", "handleCancelPending", "handleRelease", "isLeaseExpired", "getLeaseInfo", PlayerConstants.KEY_ITEMID, "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "action", "playbackQueryParams", "executeLeaseRequest", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "durationSeconds", "updateLeaseExpiration", "(D)V", "leaseDurationSeconds", "scheduleAutoRefreshIfNeeded", "scheduleAutoRefresh", "response", "handleOfflineSlotRequest", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHlsMediaAssetInfo", "(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "playbackAsset", "createMediaAssetInfo", "(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "completeWithReleased", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "completeWithError", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;Ljava/lang/Exception;)V", "LPj/h;", "LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "D", "leaseExpirationTimePoint", "J", "nextRefreshTimePoint", "_refreshesAutomatically", "Z", "LNj/r0;", "autoRefreshJob", "LNj/r0;", "released", "latestLeaseResponse", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicLong;", "operationSequence", "Ljava/util/concurrent/atomic/AtomicLong;", "cancelBeforeSequence", "automaticRefreshTimeout", "getAutomaticRefreshTimeout-UwyO8pc", "setAutomaticRefreshTimeout-LRDsOJo", "(J)V", "", "listeners", "Ljava/util/Set;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackLeaseSessionImpl implements IPlaybackLeaseSession {
    public static final int ASSET_ERROR_FLAVOR_LIST = -2;
    public static final int ASSET_ERROR_SONG_LIST = -1;
    public static final int ASSET_REQUEST_CANCELLED = 2;
    private static final double DBL_EPSILON = Math.ulp(1.0d);
    public static final double DEFAULT_LEASE_EXPIRATION_BUFFER_SECONDS = 90.0d;
    private static final long INSTANT_MIN_EPOCH = Long.MIN_VALUE;
    private static final String TAG = "PlaybackLeaseSession";
    private boolean _refreshesAutomatically;
    private InterfaceC4124r0 autoRefreshJob;
    private long automaticRefreshTimeout;
    private volatile long cancelBeforeSequence;
    private String latestLeaseResponse;
    private final double leaseExpirationBufferSeconds;
    private long leaseExpirationTimePoint;
    private final Set<IPlaybackLeaseSession.Listener> listeners;
    private long nextRefreshTimePoint;
    private final AtomicLong operationSequence;
    private final InterfaceC4682h<LeaseOperation> operations;
    private boolean released;
    private final LeaseRequestExecutor requestExecutor;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$executeLeaseRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {C13449BR.reverseFollowState, C13449BR.seeking}, m24906m = "executeLeaseRequest")
    public static final class C135151 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C135151(Continuation<? super C135151> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaybackLeaseSessionImpl.this.executeLeaseRequest(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {C13449BR.tileUrl}, m24906m = "handleOfflineSlotRequest")
    public static final class C135161 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C135161(Continuation<? super C135161> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaybackLeaseSessionImpl.this.handleOfflineSlotRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRefreshNow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {C13449BR.likeState}, m24906m = "handleRefreshNow")
    public static final class C135171 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C135171(Continuation<? super C135171> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaybackLeaseSessionImpl.this.handleRefreshNow(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestAsset$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {C13449BR.genre}, m24906m = "handleRequestAsset")
    public static final class C135181 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C135181(Continuation<? super C135181> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaybackLeaseSessionImpl.this.handleRequestAsset(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {C13449BR.isSeeAllInvisible}, m24906m = "handleRequestLease")
    public static final class C135191 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C135191(Continuation<? super C135191> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaybackLeaseSessionImpl.this.handleRequestLease(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$processOperations$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {101, 122, 124, 125}, m24906m = "processOperations")
    public static final class C135201 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C135201(Continuation<? super C135201> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlaybackLeaseSessionImpl.this.processOperations(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {C13449BR.subTitle}, m24906m = "invokeSuspend")
    public static final class C135211 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ PlaybackLeaseSessionImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135211(long j10, PlaybackLeaseSessionImpl playbackLeaseSessionImpl, Continuation<? super C135211> continuation) {
            super(2, continuation);
            this.$delayMs = j10;
            this.this$0 = playbackLeaseSessionImpl;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135211(this.$delayMs, this.this$0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C135211) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                long j10 = this.$delayMs;
                this.label = 1;
                if (C4075S.m6178b(j10, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (!this.this$0.released) {
                this.this$0.operations.mo6950e(LeaseOperation.RefreshNow.INSTANCE);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1", m24904f = "PlaybackLeaseSessionImpl.kt", m24905l = {90}, m24906m = "invokeSuspend")
    public static final class C135221 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C135221(Continuation<? super C135221> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaybackLeaseSessionImpl.this.new C135221(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C135221) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                PlaybackLeaseSessionImpl playbackLeaseSessionImpl = PlaybackLeaseSessionImpl.this;
                this.label = 1;
                if (playbackLeaseSessionImpl.processOperations(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public PlaybackLeaseSessionImpl(InterfaceC4682h<LeaseOperation> operations, InterfaceC4052G scope, LeaseRequestExecutor requestExecutor, double d10) {
        C19981l.m26525g(operations, "operations");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(requestExecutor, "requestExecutor");
        this.operations = operations;
        this.scope = scope;
        this.requestExecutor = requestExecutor;
        this.leaseExpirationBufferSeconds = d10;
        this.leaseExpirationTimePoint = Long.MIN_VALUE;
        this.nextRefreshTimePoint = Long.MIN_VALUE;
        this.operationSequence = new AtomicLong(0L);
        this.cancelBeforeSequence = Long.MIN_VALUE;
        int i10 = C2035a.f6615d;
        this.automaticRefreshTimeout = C1710a.m2907u(10, EnumC2037c.SECONDS);
        this.listeners = new LinkedHashSet();
    }

    private final void completeWithError(LeaseOperation op, Exception e10) {
        if (op instanceof LeaseOperation.RequestAsset) {
            ((LeaseOperation.RequestAsset) op).getResult().m6253u(new C8540q<>(C8541r.m11033a(e10)));
            return;
        }
        if (op instanceof LeaseOperation.RequestLease) {
            ((LeaseOperation.RequestLease) op).getResult().m6253u(Boolean.FALSE);
        } else if (op instanceof LeaseOperation.GetLeaseInfo) {
            ((LeaseOperation.GetLeaseInfo) op).getResult().m6253u("");
        } else if (op instanceof LeaseOperation.IsLeaseExpired) {
            ((LeaseOperation.IsLeaseExpired) op).getResult().m6253u(Boolean.TRUE);
        }
    }

    private final void completeWithReleased(LeaseOperation op) {
        if (op instanceof LeaseOperation.RequestAsset) {
            ((LeaseOperation.RequestAsset) op).getResult().m6253u(new C8540q<>(C8541r.m11033a(new OperationCanceledException("Released"))));
            return;
        }
        if (op instanceof LeaseOperation.RequestLease) {
            ((LeaseOperation.RequestLease) op).getResult().m6253u(Boolean.FALSE);
        } else if (op instanceof LeaseOperation.GetLeaseInfo) {
            ((LeaseOperation.GetLeaseInfo) op).getResult().m6253u("");
        } else if (op instanceof LeaseOperation.IsLeaseExpired) {
            ((LeaseOperation.IsLeaseExpired) op).getResult().m6253u(Boolean.TRUE);
        }
    }

    private final MediaAssetInfo createHlsMediaAssetInfo(long itemId, PlaybackItem playbackItem) {
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(itemId, itemId, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, 3, 7, MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH);
        mediaAssetInfo.setKeyCertUrl(playbackItem.getHlsKeyCertUrl());
        mediaAssetInfo.setKeyServerUrl(playbackItem.getHlsKeyServerUrl());
        mediaAssetInfo.setDownloadUrl(playbackItem.getHlsPlaylistUrl());
        mediaAssetInfo.setKeyServerProtocolType(playbackItem.getKeyServerProtocolType());
        return mediaAssetInfo;
    }

    private final MediaAssetInfo createMediaAssetInfo(long itemId, PlaybackAsset playbackAsset) {
        List<Sinf> sinfs = playbackAsset.getSinfs();
        if (sinfs == null || !(!sinfs.isEmpty())) {
            MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(itemId, itemId, playbackAsset.getFlavor(), 3, 1, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
            mediaAssetInfo.setDownloadUrl(playbackAsset.getURL());
            mediaAssetInfo.setDownloadKey(playbackAsset.getDownloadKey());
            Long fileSize = playbackAsset.getFileSize();
            mediaAssetInfo.setFileSize(fileSize != null ? fileSize.longValue() : 0L);
            return mediaAssetInfo;
        }
        MediaAssetInfo mediaAssetInfo2 = new MediaAssetInfo(itemId, itemId, playbackAsset.getFlavor(), 3, 3, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
        mediaAssetInfo2.setDownloadUrl(playbackAsset.getURL());
        mediaAssetInfo2.setDownloadKey(playbackAsset.getDownloadKey());
        Long fileSize2 = playbackAsset.getFileSize();
        if (fileSize2 != null) {
            mediaAssetInfo2.setFileSize(fileSize2.longValue());
        }
        for (Sinf sinf : playbackAsset.getSinfs()) {
            Integer numComponent1 = sinf.getId();
            byte[] bArrComponent2 = sinf.getSinf();
            byte[] bArrComponent3 = sinf.getSinf2();
            if (!(bArrComponent2.length == 0)) {
                if (!(bArrComponent3.length == 0)) {
                    mediaAssetInfo2.addSinf(numComponent1 != null ? numComponent1.intValue() : 0, bArrComponent2, bArrComponent3);
                }
            }
        }
        return mediaAssetInfo2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeLeaseRequest(Long l, LeaseAction leaseAction, String str, Continuation<? super LeasePlaybackResponse> continuation) {
        C135151 c135151;
        if (continuation instanceof C135151) {
            c135151 = (C135151) continuation;
            int i10 = c135151.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135151.label = i10 - Integer.MIN_VALUE;
            } else {
                c135151 = new C135151(continuation);
            }
        } else {
            c135151 = new C135151(continuation);
        }
        Object objExecute = c135151.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135151.label;
        if (i11 == 0) {
            C8541r.m11034b(objExecute);
            Objects.toString(leaseAction);
            LeaseRequestExecutor leaseRequestExecutor = this.requestExecutor;
            c135151.L$0 = this;
            c135151.L$1 = l;
            c135151.L$2 = leaseAction;
            c135151.label = 1;
            objExecute = leaseRequestExecutor.execute(l, leaseAction, str, c135151);
            if (objExecute != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LeasePlaybackResponse leasePlaybackResponse = (LeasePlaybackResponse) c135151.L$0;
            C8541r.m11034b(objExecute);
            return leasePlaybackResponse;
        }
        leaseAction = (LeaseAction) c135151.L$2;
        l = (Long) c135151.L$1;
        this = (PlaybackLeaseSessionImpl) c135151.L$0;
        C8541r.m11034b(objExecute);
        LeasePlaybackResponse leasePlaybackResponse2 = (LeasePlaybackResponse) objExecute;
        this.latestLeaseResponse = "action: " + leaseAction + ", response: " + leasePlaybackResponse2;
        leasePlaybackResponse2.getDidEndLease();
        leasePlaybackResponse2.getFailureType();
        leasePlaybackResponse2.getStatus();
        leasePlaybackResponse2.getHttpStatusCode();
        leasePlaybackResponse2.getLeaseDurationInSeconds();
        String subKeyBag = leasePlaybackResponse2.getSubKeyBag();
        if (subKeyBag != null) {
            new Integer(subKeyBag.length());
        }
        String keyBag = leasePlaybackResponse2.getKeyBag();
        if (keyBag != null) {
            new Integer(keyBag.length());
        }
        List<PlaybackItem> playbackItemList = leasePlaybackResponse2.getPlaybackItemList();
        if (playbackItemList != null) {
            new Integer(playbackItemList.size());
        }
        if (leasePlaybackResponse2.getDidEndLease()) {
            for (IPlaybackLeaseSession.Listener listener : this.listeners) {
                StoreErrorCondition error = leasePlaybackResponse2.getError();
                listener.onLeaseEnded(error != null ? error.getErrorCode() : 0);
            }
        }
        StoreErrorCondition error2 = leasePlaybackResponse2.getError();
        if (error2 != null) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((IPlaybackLeaseSession.Listener) it.next()).onError(error2.getErrorCode(), l != null ? l.toString() : null);
            }
        }
        c135151.L$0 = leasePlaybackResponse2;
        c135151.L$1 = null;
        c135151.L$2 = null;
        c135151.label = 2;
        return this.handleOfflineSlotRequest(leasePlaybackResponse2, c135151) == enumC18475a ? enumC18475a : leasePlaybackResponse2;
    }

    public static /* synthetic */ Object executeLeaseRequest$default(PlaybackLeaseSessionImpl playbackLeaseSessionImpl, Long l, LeaseAction leaseAction, String str, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        return playbackLeaseSessionImpl.executeLeaseRequest(l, leaseAction, str, continuation);
    }

    private final String getLeaseInfo() {
        int iFairplaySubscriptionStatus = PlaybackStoreConfigurationImpl.INSTANCE.getInstance().fairplaySubscriptionStatus();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("refreshesAutomatically=" + this._refreshesAutomatically);
        sb2.append(", leaseExpiration=" + this.leaseExpirationTimePoint);
        sb2.append(", nextRefresh=" + this.nextRefreshTimePoint);
        sb2.append(", fairplaySubscriptionStatus=" + iFairplaySubscriptionStatus);
        sb2.append(", latestLeaseResponse=" + this.latestLeaseResponse);
        return sb2.toString();
    }

    private final void handleAssetError(StoreErrorCondition error, LeaseOperation.RequestAsset op) {
        Exception exc;
        int errorCode = error.getErrorCode();
        String description = error.getDescription();
        if (errorCode == -2) {
            C18088c.m24076c(new InvalidAssetFlavorListException(C0496J.m865b(op.getItemId(), "Invalid asset FLAVOR LIST for response: ")));
        } else if (errorCode == -1) {
            C18088c.m24076c(new InvalidAssetSongListException(C0496J.m865b(op.getItemId(), "Invalid asset SONG LIST for response: ")));
        } else {
            if (errorCode == 2) {
                op.getResult().m6253u(new C8540q<>(C8541r.m11033a(new OperationCanceledException("Asset Request was cancelled."))));
                return;
            }
            if (errorCode != 3770) {
                long itemId = op.getItemId();
                StringBuilder sb2 = new StringBuilder("Invalid asset response: ");
                sb2.append(itemId);
                sb2.append(" errorCode: ");
                sb2.append(errorCode);
                C18088c.m24076c(new InvalidAssetException(C2446B.m3847a(sb2, " errorMessage: ", description)));
            } else {
                op.getItemId();
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((IPlaybackLeaseSession.Listener) it.next()).onError(errorCode, String.valueOf(op.getItemId()));
                }
            }
        }
        InterfaceC4123r<C8540q<MediaAssetInfo>> result = op.getResult();
        if (errorCode == 3770) {
            exc = new ErrorConditionException("PLAYBACK_ERRORCODE_AGE_VERIFICATION_REQUIRED", errorCode);
        } else {
            exc = new Exception("Lease error: " + errorCode + " - " + description);
        }
        result.m6253u(new C8540q<>(C8541r.m11033a(exc)));
    }

    private final void handleCancelPending() {
        this.operationSequence.get();
    }

    private final void handleEndLease() {
        InterfaceC4124r0 interfaceC4124r0 = this.autoRefreshJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.autoRefreshJob = null;
        this.leaseExpirationTimePoint = Long.MIN_VALUE;
        this.nextRefreshTimePoint = Long.MIN_VALUE;
        this.requestExecutor.stopSubscriptionLease();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleOfflineSlotRequest(LeasePlaybackResponse leasePlaybackResponse, Continuation<? super Unit> continuation) {
        C135161 c135161;
        if (continuation instanceof C135161) {
            c135161 = (C135161) continuation;
            int i10 = c135161.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135161.label = i10 - Integer.MIN_VALUE;
            } else {
                c135161 = new C135161(continuation);
            }
        } else {
            c135161 = new C135161(continuation);
        }
        Object subscriptionStatus = c135161.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135161.label;
        if (i11 == 0) {
            C8541r.m11034b(subscriptionStatus);
            if (C19981l.m26521c(leasePlaybackResponse.getOfflineSlotAvailable(), Boolean.TRUE)) {
                LeaseRequestExecutor leaseRequestExecutor = this.requestExecutor;
                c135161.label = 1;
                subscriptionStatus = leaseRequestExecutor.getSubscriptionStatus(c135161);
                if (subscriptionStatus == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(subscriptionStatus);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object handleRefreshNow(Continuation<? super Unit> continuation) {
        C135171 c135171;
        PlaybackLeaseSessionImpl playbackLeaseSessionImpl;
        if (continuation instanceof C135171) {
            c135171 = (C135171) continuation;
            int i10 = c135171.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135171.label = i10 - Integer.MIN_VALUE;
            } else {
                c135171 = new C135171(continuation);
            }
        } else {
            c135171 = new C135171(continuation);
        }
        C135171 c135172 = c135171;
        Object objExecuteLeaseRequest$default = c135172.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135172.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objExecuteLeaseRequest$default);
                LeaseAction leaseAction = LeaseAction.Renew;
                c135172.L$0 = this;
                c135172.label = 1;
                objExecuteLeaseRequest$default = executeLeaseRequest$default(this, null, leaseAction, null, c135172, 4, null);
                if (objExecuteLeaseRequest$default == enumC18475a) {
                    return enumC18475a;
                }
                playbackLeaseSessionImpl = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                playbackLeaseSessionImpl = (PlaybackLeaseSessionImpl) c135172.L$0;
                C8541r.m11034b(objExecuteLeaseRequest$default);
            }
            LeasePlaybackResponse leasePlaybackResponse = (LeasePlaybackResponse) objExecuteLeaseRequest$default;
            if (PlaybackLeaseSessionImplKt.isSuccessful(leasePlaybackResponse)) {
                playbackLeaseSessionImpl.updateLeaseExpiration(leasePlaybackResponse.getLeaseDurationInSeconds());
                playbackLeaseSessionImpl.scheduleAutoRefreshIfNeeded(leasePlaybackResponse.getLeaseDurationInSeconds());
                leasePlaybackResponse.getLeaseDurationInSeconds();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Unit.f64582a;
    }

    private final void handleRelease() {
        this.released = true;
        InterfaceC4124r0 interfaceC4124r0 = this.autoRefreshJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.autoRefreshJob = null;
        this.listeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleRequestAsset(LeaseOperation.RequestAsset requestAsset, Continuation<? super Unit> continuation) {
        C135181 c135181;
        if (continuation instanceof C135181) {
            c135181 = (C135181) continuation;
            int i10 = c135181.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135181.label = i10 - Integer.MIN_VALUE;
            } else {
                c135181 = new C135181(continuation);
            }
        } else {
            c135181 = new C135181(continuation);
        }
        Object objExecuteLeaseRequest = c135181.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135181.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objExecuteLeaseRequest);
                requestAsset.getItemId();
                LeaseAction leaseAction = requestAsset.getForceLeaseAcquisition() ? LeaseAction.Begin : LeaseAction.Renew;
                Long l = new Long(requestAsset.getItemId());
                String playbackQueryParams = requestAsset.getPlaybackQueryParams();
                c135181.L$0 = this;
                c135181.L$1 = requestAsset;
                c135181.label = 1;
                objExecuteLeaseRequest = executeLeaseRequest(l, leaseAction, playbackQueryParams, c135181);
                if (objExecuteLeaseRequest == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                requestAsset = (LeaseOperation.RequestAsset) c135181.L$1;
                this = (PlaybackLeaseSessionImpl) c135181.L$0;
                C8541r.m11034b(objExecuteLeaseRequest);
            }
            LeasePlaybackResponse leasePlaybackResponse = (LeasePlaybackResponse) objExecuteLeaseRequest;
            StoreErrorCondition error = leasePlaybackResponse.getError();
            if (error != null) {
                this.handleAssetError(error, requestAsset);
                return Unit.f64582a;
            }
            List<PlaybackItem> playbackItemList = leasePlaybackResponse.getPlaybackItemList();
            PlaybackItem playbackItem = null;
            Object obj = null;
            if (playbackItemList != null) {
                for (Object obj2 : playbackItemList) {
                    if (((PlaybackItem) obj2).getSongId() == requestAsset.getItemId()) {
                        obj = obj2;
                        break;
                    }
                }
                playbackItem = (PlaybackItem) obj;
            }
            if (playbackItem == null) {
                requestAsset.getItemId();
                this.handleAssetError(new StoreErrorCondition(-1, null, null, 6, null), requestAsset);
                return Unit.f64582a;
            }
            Objects.toString(requestAsset.getFlavors());
            MediaAssetInfo mediaAssetInfoResolveMediaAsset = this.resolveMediaAsset(requestAsset, playbackItem);
            if (mediaAssetInfoResolveMediaAsset == null) {
                this.handleAssetError(new StoreErrorCondition(-2, null, null, 6, null), requestAsset);
                return Unit.f64582a;
            }
            if (PlaybackLeaseSessionImplKt.isSuccessful(leasePlaybackResponse)) {
                this.updateLeaseExpiration(leasePlaybackResponse.getLeaseDurationInSeconds());
                this.scheduleAutoRefreshIfNeeded(leasePlaybackResponse.getLeaseDurationInSeconds());
            }
            requestAsset.getResult().m6253u(new C8540q<>(mediaAssetInfoResolveMediaAsset));
            return Unit.f64582a;
        } catch (Exception e10) {
            e10.getMessage();
            requestAsset.getResult().m6253u(new C8540q<>(C8541r.m11033a(e10)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleRequestLease(LeaseOperation.RequestLease requestLease, Continuation<? super Unit> continuation) {
        C135191 c135191;
        if (continuation instanceof C135191) {
            c135191 = (C135191) continuation;
            int i10 = c135191.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135191.label = i10 - Integer.MIN_VALUE;
            } else {
                c135191 = new C135191(continuation);
            }
        } else {
            c135191 = new C135191(continuation);
        }
        Object objM6184c = c135191.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135191.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6184c);
                requestLease.getForceLeaseAcquisition();
                LeaseAction leaseAction = requestLease.getForceLeaseAcquisition() ? LeaseAction.Begin : LeaseAction.Renew;
                long automaticRefreshTimeout = getAutomaticRefreshTimeout();
                PlaybackLeaseSessionImpl$handleRequestLease$response$1 playbackLeaseSessionImpl$handleRequestLease$response$1 = new PlaybackLeaseSessionImpl$handleRequestLease$response$1(this, leaseAction, null);
                c135191.L$0 = this;
                c135191.L$1 = requestLease;
                c135191.label = 1;
                objM6184c = C4076S0.m6184c(automaticRefreshTimeout, playbackLeaseSessionImpl$handleRequestLease$response$1, c135191);
                if (objM6184c == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                requestLease = (LeaseOperation.RequestLease) c135191.L$1;
                this = (PlaybackLeaseSessionImpl) c135191.L$0;
                C8541r.m11034b(objM6184c);
            }
            LeasePlaybackResponse leasePlaybackResponse = (LeasePlaybackResponse) objM6184c;
            boolean zIsSuccessful = PlaybackLeaseSessionImplKt.isSuccessful(leasePlaybackResponse);
            if (zIsSuccessful) {
                this.updateLeaseExpiration(leasePlaybackResponse.getLeaseDurationInSeconds());
                this.scheduleAutoRefreshIfNeeded(leasePlaybackResponse.getLeaseDurationInSeconds());
            }
            leasePlaybackResponse.getLeaseDurationInSeconds();
            requestLease.getResult().m6253u(Boolean.valueOf(zIsSuccessful));
        } catch (Exception e10) {
            e10.getMessage();
            requestLease.getResult().m6253u(Boolean.FALSE);
        }
        return Unit.f64582a;
    }

    private final void handleSetAutoRefresh(boolean enabled) {
        this._refreshesAutomatically = enabled;
        if (enabled) {
            if (this.nextRefreshTimePoint > System.currentTimeMillis()) {
                scheduleAutoRefresh();
            }
        } else {
            InterfaceC4124r0 interfaceC4124r0 = this.autoRefreshJob;
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            this.autoRefreshJob = null;
        }
    }

    private final boolean isLeaseExpired() {
        return this.leaseExpirationTimePoint == Long.MIN_VALUE || System.currentTimeMillis() >= this.leaseExpirationTimePoint;
    }

    private final boolean playbackItemHasHlsAsset(PlaybackItem playbackItem) {
        String hlsPlaylistUrl;
        String hlsKeyServerUrl;
        String hlsKeyCertUrl;
        String keyServerProtocolType;
        return (playbackItem == null || (hlsPlaylistUrl = playbackItem.getHlsPlaylistUrl()) == null || hlsPlaylistUrl.length() == 0 || (hlsKeyServerUrl = playbackItem.getHlsKeyServerUrl()) == null || hlsKeyServerUrl.length() == 0 || (hlsKeyCertUrl = playbackItem.getHlsKeyCertUrl()) == null || hlsKeyCertUrl.length() == 0 || (keyServerProtocolType = playbackItem.getKeyServerProtocolType()) == null || keyServerProtocolType.length() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0128 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013e A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0151 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0160 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0168 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0170 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019a A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:76:0x019e A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5 A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:37:0x00bc, B:39:0x00cd, B:41:0x00da, B:43:0x00e7, B:46:0x0116, B:49:0x0128, B:51:0x012c, B:54:0x013e, B:56:0x0142, B:59:0x0151, B:61:0x0155, B:62:0x0160, B:64:0x0164, B:65:0x0168, B:67:0x016c, B:68:0x0170, B:70:0x0174, B:71:0x0183, B:73:0x0187, B:74:0x019a, B:76:0x019e, B:78:0x01a5, B:79:0x01aa), top: B:84:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01a1 -> B:26:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object processOperations(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.processOperations(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final MediaAssetInfo resolveMediaAsset(LeaseOperation.RequestAsset op, PlaybackItem playbackItem) {
        PlaybackAsset playbackAsset;
        for (String str : op.getFlavors()) {
            if (C1732w.m2980y(str, DownloadRequest.TYPE_HLS, true) && playbackItemHasHlsAsset(playbackItem)) {
                return createHlsMediaAssetInfo(op.getItemId(), playbackItem);
            }
            PlaybackAsset playbackAssetAssetForFlavor = playbackItem.assetForFlavor(str);
            if (playbackAssetAssetForFlavor != null) {
                return createMediaAssetInfo(op.getItemId(), playbackAssetAssetForFlavor);
            }
        }
        List<PlaybackAsset> assets = playbackItem.getAssets();
        if (assets != null && (playbackAsset = (PlaybackAsset) C10083v.m14449e0(0, assets)) != null) {
            return createMediaAssetInfo(op.getItemId(), playbackAsset);
        }
        op.getItemId();
        return null;
    }

    private final void scheduleAutoRefresh() {
        InterfaceC4124r0 interfaceC4124r0 = this.autoRefreshJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        long jCurrentTimeMillis = this.nextRefreshTimePoint - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return;
        }
        this.autoRefreshJob = C4101g.m6221c(this.scope, null, null, new C135211(jCurrentTimeMillis, this, null), 3);
    }

    private final void scheduleAutoRefreshIfNeeded(double leaseDurationSeconds) {
        if (this._refreshesAutomatically) {
            if (leaseDurationSeconds <= DBL_EPSILON) {
                this.nextRefreshTimePoint = Long.MIN_VALUE;
            } else if (leaseDurationSeconds <= this.leaseExpirationBufferSeconds) {
                this.operations.mo6950e(LeaseOperation.RefreshNow.INSTANCE);
                this.nextRefreshTimePoint = Long.MIN_VALUE;
            } else {
                this.nextRefreshTimePoint = System.currentTimeMillis() + ((long) ((leaseDurationSeconds - this.leaseExpirationBufferSeconds) * ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)));
                scheduleAutoRefresh();
            }
        }
    }

    private final void updateLeaseExpiration(double durationSeconds) {
        long jCurrentTimeMillis;
        if (durationSeconds <= 0.0d) {
            jCurrentTimeMillis = Long.MIN_VALUE;
        } else {
            jCurrentTimeMillis = (((long) durationSeconds) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + System.currentTimeMillis();
        }
        this.leaseExpirationTimePoint = jCurrentTimeMillis;
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void addListener(IPlaybackLeaseSession.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: beginLease-8Mi8wO0 */
    public Object mo32324beginLease8Mi8wO0(PlaybackLeaseMessage playbackLeaseMessage, long j10, Continuation<? super LeasePlaybackResponse> continuation) {
        return C4076S0.m6184c(j10, new PlaybackLeaseSessionImpl$beginLease$2(this, null), continuation);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void cancelAllAssetRequests() {
        this.cancelBeforeSequence = this.operationSequence.get();
        this.operations.mo6950e(LeaseOperation.CancelPending.INSTANCE);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void endLease() {
        this.operations.mo6950e(LeaseOperation.EndLease.INSTANCE);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: getAsset-8Mi8wO0 */
    public Object mo32325getAsset8Mi8wO0(PlaybackLeaseMessage playbackLeaseMessage, long j10, Continuation<? super LeasePlaybackResponse> continuation) {
        return C4076S0.m6184c(j10, new PlaybackLeaseSessionImpl$getAsset$2(this, playbackLeaseMessage, null), continuation);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: getAutomaticRefreshTimeout-UwyO8pc, reason: from getter */
    public long getAutomaticRefreshTimeout() {
        return this.automaticRefreshTimeout;
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public String getCurrentLeaseInformation() {
        return getLeaseInfo();
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public long getNextSequence() {
        return this.operationSequence.incrementAndGet();
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: refreshLease-8Mi8wO0 */
    public Object mo32327refreshLease8Mi8wO0(PlaybackLeaseMessage playbackLeaseMessage, long j10, Continuation<? super LeasePlaybackResponse> continuation) {
        return C4076S0.m6184c(j10, new PlaybackLeaseSessionImpl$refreshLease$2(this, null), continuation);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: refreshesAutomatically, reason: from getter */
    public boolean get_refreshesAutomatically() {
        return this._refreshesAutomatically;
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void release() {
        this.operations.mo6950e(LeaseOperation.Release.INSTANCE);
        this.operations.mo6941H(null);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void removeListener(IPlaybackLeaseSession.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: setAutomaticRefreshTimeout-LRDsOJo */
    public void mo32328setAutomaticRefreshTimeoutLRDsOJo(long j10) {
        this.automaticRefreshTimeout = j10;
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void setRefreshesAutomatically(boolean value) {
        this.operations.mo6950e(new LeaseOperation.SetAutoRefresh(value));
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void start() {
        C4101g.m6221c(this.scope, null, null, new C135221(null), 3);
    }

    public /* synthetic */ PlaybackLeaseSessionImpl(InterfaceC4682h interfaceC4682h, InterfaceC4052G interfaceC4052G, LeaseRequestExecutor leaseRequestExecutor, double d10, int i10, C19976g c19976g) {
        this(interfaceC4682h, interfaceC4052G, (i10 & 4) != 0 ? LeaseRequestExecutorFactory.INSTANCE.create() : leaseRequestExecutor, (i10 & 8) != 0 ? 90.0d : d10);
    }
}
