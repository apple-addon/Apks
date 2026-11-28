package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J \u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010!J \u0010$\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b#\u0010!J \u0010&\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b%\u0010!J\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\u000fJ\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010\u000fJ\u0010\u00100\u001a\u00020\rH\u0082@¢\u0006\u0004\b0\u00101J\u0018\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b4\u00105J!\u00109\u001a\u0004\u0018\u0001082\u0006\u00103\u001a\u0002022\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020;2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b?\u0010@J\u0018\u0010B\u001a\u00020\r2\u0006\u00103\u001a\u00020AH\u0082@¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\rH\u0082@¢\u0006\u0004\bD\u00101J\u0017\u0010F\u001a\u00020\r2\u0006\u0010E\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u0010\u0015J\u000f\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\bG\u0010\u000fJ\u000f\u0010H\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010\u000fJ\u000f\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bI\u0010\u000fJ\u000f\u0010J\u001a\u00020\u0010H\u0002¢\u0006\u0004\bJ\u0010\u0012J\u000f\u0010K\u001a\u00020,H\u0002¢\u0006\u0004\bK\u0010.J.\u0010P\u001a\u00020\u001f2\b\u0010L\u001a\u0004\u0018\u00010)2\u0006\u0010N\u001a\u00020M2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010,H\u0082@¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010R\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010TJ\u000f\u0010W\u001a\u00020\rH\u0002¢\u0006\u0004\bW\u0010\u000fJ\u0018\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u001fH\u0082@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010[\u001a\u0002082\u0006\u0010L\u001a\u00020)2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010_\u001a\u0002082\u0006\u0010L\u001a\u00020)2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\ba\u0010bJ#\u0010f\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00032\n\u0010e\u001a\u00060cj\u0002`dH\u0002¢\u0006\u0004\bf\u0010gR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010hR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010iR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010jR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010kR\u0016\u0010l\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010mR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010t\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010mR\"\u0010{\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b{\u0010m\u001a\u0004\b|\u0010+\"\u0004\b}\u0010~R\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "LPj/h;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "operations", "LNj/G;", "scope", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "requestExecutor", "", "leaseExpirationBufferSeconds", "<init>", "(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;D)V", "", "start", "()V", "", "refreshesAutomatically", "()Z", "value", "setRefreshesAutomatically", "(Z)V", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;", "listener", "addListener", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V", "removeListener", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "message", "LHj/a;", "timeout", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "getAsset-8Mi8wO0", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAsset", "beginLease-8Mi8wO0", "beginLease", "refreshLease-8Mi8wO0", "refreshLease", "endLease", "cancelAllAssetRequests", "", "getNextSequence", "()J", "", "getCurrentLeaseInformation", "()Ljava/lang/String;", "release", "processOperations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "op", "handleRequestAsset", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "playbackItem", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "resolveMediaAsset", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "error", "handleAssetError", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V", "playbackItemHasHlsAsset", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Z", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "handleRequestLease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRefreshNow", "enabled", "handleSetAutoRefresh", "handleEndLease", "handleCancelPending", "handleRelease", "isLeaseExpired", "getLeaseInfo", "itemId", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "action", "playbackQueryParams", "executeLeaseRequest", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "durationSeconds", "updateLeaseExpiration", "(D)V", "leaseDurationSeconds", "scheduleAutoRefreshIfNeeded", "scheduleAutoRefresh", "response", "handleOfflineSlotRequest", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHlsMediaAssetInfo", "(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "playbackAsset", "createMediaAssetInfo", "(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "completeWithReleased", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "completeWithError", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;Ljava/lang/Exception;)V", "LPj/h;", "LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "D", "leaseExpirationTimePoint", "J", "nextRefreshTimePoint", "_refreshesAutomatically", "Z", "LNj/r0;", "autoRefreshJob", "LNj/r0;", "released", "latestLeaseResponse", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicLong;", "operationSequence", "Ljava/util/concurrent/atomic/AtomicLong;", "cancelBeforeSequence", "automaticRefreshTimeout", "getAutomaticRefreshTimeout-UwyO8pc", "setAutomaticRefreshTimeout-LRDsOJo", "(J)V", "", "listeners", "Ljava/util/Set;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackLeaseSessionImpl implements com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession {
    public static final int ASSET_ERROR_FLAVOR_LIST = -2;
    public static final int ASSET_ERROR_SONG_LIST = -1;
    public static final int ASSET_REQUEST_CANCELLED = 2;
    public static final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.Companion Companion = null;
    private static final double DBL_EPSILON = 0.0d;
    public static final double DEFAULT_LEASE_EXPIRATION_BUFFER_SECONDS = 90.0d;
    private static final long INSTANT_MIN_EPOCH = Long.MIN_VALUE;
    private static final java.lang.String TAG = "PlaybackLeaseSession";
    private boolean _refreshesAutomatically;
    private Nj.InterfaceC1721r0 autoRefreshJob;
    private long automaticRefreshTimeout;
    private volatile long cancelBeforeSequence;
    private java.lang.String latestLeaseResponse;
    private final double leaseExpirationBufferSeconds;
    private long leaseExpirationTimePoint;
    private final java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener> listeners;
    private long nextRefreshTimePoint;
    private final java.util.concurrent.atomic.AtomicLong operationSequence;
    private final Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> operations;
    private boolean released;
    private final com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor requestExecutor;
    private final Nj.G scope;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$Companion;", "", "<init>", "()V", "TAG", "", "DEFAULT_LEASE_EXPIRATION_BUFFER_SECONDS", "", "INSTANT_MIN_EPOCH", "", "DBL_EPSILON", "ASSET_ERROR_SONG_LIST", "", "ASSET_ERROR_FLAVOR_LIST", "ASSET_REQUEST_CANCELLED", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$executeLeaseRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", f = "PlaybackLeaseSessionImpl.kt", l = {362, 376}, m = "executeLeaseRequest")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public AnonymousClass1(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$executeLeaseRequest(r2, r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", f = "PlaybackLeaseSessionImpl.kt", l = {438}, m = "handleOfflineSlotRequest")
    public static final class C38601 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38601(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38601> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$handleOfflineSlotRequest(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRefreshNow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", f = "PlaybackLeaseSessionImpl.kt", l = {271}, m = "handleRefreshNow")
    public static final class C38611 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38611(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38611> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$handleRefreshNow(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestAsset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", f = "PlaybackLeaseSessionImpl.kt", l = {152}, m = "handleRequestAsset")
    public static final class C38621 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38621(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38621> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$handleRequestAsset(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", f = "PlaybackLeaseSessionImpl.kt", l = {250}, m = "handleRequestLease")
    public static final class C38631 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38631(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38631> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$handleRequestLease(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$processOperations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl", f = "PlaybackLeaseSessionImpl.kt", l = {101, 122, 124, 125}, m = "processOperations")
    public static final class C38641 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38641(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38641> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$processOperations(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1", f = "PlaybackLeaseSessionImpl.kt", l = {423}, m = "invokeSuspend")
    public static final class C38651 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38651(long r1, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38651> r4) {
                r0 = this;
                r0.$delayMs = r1
                r0.this$0 = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1 r3 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1
                long r0 = r2.$delayMs
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = r2.this$0
                r3.<init>(r0, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38651) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L23
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                long r3 = r5.$delayMs
                r5.label = r2
                java.lang.Object r6 = Nj.S.b(r3, r5)
                if (r6 != r0) goto L23
                return r0
            L23:
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r6 = r5.this$0
                boolean r6 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$getReleased$p(r6)
                if (r6 != 0) goto L36
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r5 = r5.this$0
                Pj.h r5 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$getOperations$p(r5)
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RefreshNow r6 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RefreshNow.INSTANCE
                r5.e(r6)
            L36:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1", f = "PlaybackLeaseSessionImpl.kt", l = {90}, m = "invokeSuspend")
    public static final class C38661 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl this$0;

        public C38661(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38661> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1 r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38661) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r4 = r3.this$0
                r3.label = r2
                java.lang.Object r3 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.access$processOperations(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$Companion r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.Companion = r0
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = java.lang.Math.ulp(r0)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.DBL_EPSILON = r0
            return
    }

    public PlaybackLeaseSessionImpl(Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r2, Nj.G r3, com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r4, double r5) {
            r1 = this;
            java.lang.String r0 = "operations"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "requestExecutor"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.operations = r2
            r1.scope = r3
            r1.requestExecutor = r4
            r1.leaseExpirationBufferSeconds = r5
            r2 = -9223372036854775808
            r1.leaseExpirationTimePoint = r2
            r1.nextRefreshTimePoint = r2
            java.util.concurrent.atomic.AtomicLong r4 = new java.util.concurrent.atomic.AtomicLong
            r5 = 0
            r4.<init>(r5)
            r1.operationSequence = r4
            r1.cancelBeforeSequence = r2
            int r2 = Hj.a.f6551d
            r2 = 10
            Hj.c r3 = Hj.c.SECONDS
            long r2 = Gj.C1149a.u(r2, r3)
            r1.automaticRefreshTimeout = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.listeners = r2
            return
    }

    public /* synthetic */ PlaybackLeaseSessionImpl(Pj.h r7, Nj.G r8, com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r9, double r10, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto La
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory r9 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory.INSTANCE
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r9 = r9.create()
        La:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L14
            r10 = 4636033603912859648(0x4056800000000000, double:90.0)
        L14:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ java.lang.Object access$executeLeaseRequest(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, java.lang.Long r1, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.executeLeaseRequest(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ Pj.h access$getOperations$p(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0) {
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r0 = r0.operations
            return r0
    }

    public static final /* synthetic */ boolean access$getReleased$p(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0) {
            boolean r0 = r0.released
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleOfflineSlotRequest(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.handleOfflineSlotRequest(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleRefreshNow(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.handleRefreshNow(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleRequestAsset(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.handleRequestAsset(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$handleRequestLease(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.handleRequestLease(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processOperations(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.processOperations(r1)
            return r0
    }

    private final void completeWithError(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r1, java.lang.Exception r2) {
            r0 = this;
            boolean r0 = r1 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset
            if (r0 == 0) goto L17
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r1 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r1
            Nj.r r0 = r1.getResult()
            ai.q$a r1 = p020ai.r.a(r2)
            ai.q r2 = new ai.q
            r2.<init>(r1)
            r0.u(r2)
            return
        L17:
            boolean r0 = r1 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease
            if (r0 == 0) goto L27
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r1 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease) r1
            Nj.r r0 = r1.getResult()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.u(r1)
            return
        L27:
            boolean r0 = r1 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo
            if (r0 == 0) goto L37
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r1 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo) r1
            Nj.r r0 = r1.getResult()
            java.lang.String r1 = ""
            r0.u(r1)
            return
        L37:
            boolean r0 = r1 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired
            if (r0 == 0) goto L46
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r1 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired) r1
            Nj.r r0 = r1.getResult()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.u(r1)
        L46:
            return
    }

    private final void completeWithReleased(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r2) {
            r1 = this;
            boolean r1 = r2 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset
            if (r1 == 0) goto L1e
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r2 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r2
            Nj.r r1 = r2.getResult()
            android.os.OperationCanceledException r2 = new android.os.OperationCanceledException
            java.lang.String r0 = "Released"
            r2.<init>(r0)
            ai.q$a r2 = p020ai.r.a(r2)
            ai.q r0 = new ai.q
            r0.<init>(r2)
            r1.u(r0)
            return
        L1e:
            boolean r1 = r2 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease
            if (r1 == 0) goto L2e
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r2 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease) r2
            Nj.r r1 = r2.getResult()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.u(r2)
            return
        L2e:
            boolean r1 = r2 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo
            if (r1 == 0) goto L3e
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r2 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo) r2
            Nj.r r1 = r2.getResult()
            java.lang.String r2 = ""
            r1.u(r2)
            return
        L3e:
            boolean r1 = r2 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired
            if (r1 == 0) goto L4d
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r2 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired) r2
            Nj.r r1 = r2.getResult()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.u(r2)
        L4d:
            return
    }

    private final com.apple.android.music.playback.model.MediaAssetInfo createHlsMediaAssetInfo(long r10, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r12) {
            r9 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = new com.apple.android.music.playback.model.MediaAssetInfo
            r7 = 7
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH
            java.lang.String r5 = "HLS"
            r6 = 3
            r3 = r10
            r1 = r10
            r0.<init>(r1, r3, r5, r6, r7, r8)
            java.lang.String r9 = r12.getHlsKeyCertUrl()
            r0.setKeyCertUrl(r9)
            java.lang.String r9 = r12.getHlsKeyServerUrl()
            r0.setKeyServerUrl(r9)
            java.lang.String r9 = r12.getHlsPlaylistUrl()
            r0.setDownloadUrl(r9)
            java.lang.String r9 = r12.getKeyServerProtocolType()
            r0.setKeyServerProtocolType(r9)
            return r0
    }

    private final com.apple.android.music.playback.model.MediaAssetInfo createMediaAssetInfo(long r18, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r20) {
            r17 = this;
            java.util.List r0 = r20.getSinfs()
            if (r0 == 0) goto L7a
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 != r1) goto L7a
            com.apple.android.music.playback.model.MediaAssetInfo r2 = new com.apple.android.music.playback.model.MediaAssetInfo
            java.lang.String r7 = r20.getFlavor()
            r9 = 3
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r10 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r8 = 3
            r5 = r18
            r3 = r18
            r2.<init>(r3, r5, r7, r8, r9, r10)
            java.lang.String r0 = r20.getURL()
            r2.setDownloadUrl(r0)
            java.lang.String r0 = r20.getDownloadKey()
            r2.setDownloadKey(r0)
            java.lang.Long r0 = r20.getFileSize()
            if (r0 == 0) goto L3c
            long r3 = r0.longValue()
            r2.setFileSize(r3)
        L3c:
            java.util.List r0 = r20.getSinfs()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L46:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L79
            java.lang.Object r3 = r0.next()
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf r3 = (com.apple.android.music.playback.player.kotlinlease.lease.Sinf) r3
            java.lang.Integer r4 = r3.component1()
            byte[] r5 = r3.component2()
            byte[] r3 = r3.component3()
            int r6 = r5.length
            r7 = 0
            if (r6 != 0) goto L64
            r6 = r1
            goto L65
        L64:
            r6 = r7
        L65:
            if (r6 != 0) goto L46
            int r6 = r3.length
            if (r6 != 0) goto L6c
            r6 = r1
            goto L6d
        L6c:
            r6 = r7
        L6d:
            if (r6 != 0) goto L46
            if (r4 == 0) goto L75
            int r7 = r4.intValue()
        L75:
            r2.addSinf(r7, r5, r3)
            goto L46
        L79:
            return r2
        L7a:
            com.apple.android.music.playback.model.MediaAssetInfo r8 = new com.apple.android.music.playback.model.MediaAssetInfo
            java.lang.String r13 = r20.getFlavor()
            r15 = 1
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r16 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r14 = 3
            r11 = r18
            r9 = r18
            r8.<init>(r9, r11, r13, r14, r15, r16)
            java.lang.String r0 = r20.getURL()
            r8.setDownloadUrl(r0)
            java.lang.String r0 = r20.getDownloadKey()
            r8.setDownloadKey(r0)
            java.lang.Long r0 = r20.getFileSize()
            if (r0 == 0) goto La4
            long r0 = r0.longValue()
            goto La6
        La4:
            r0 = 0
        La6:
            r8.setFileSize(r0)
            return r8
    }

    private final java.lang.Object executeLeaseRequest(java.lang.Long r8, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r9, java.lang.String r10, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r11) {
            r7 = this;
            boolean r0 = r11 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$executeLeaseRequest$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$executeLeaseRequest$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$executeLeaseRequest$1
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r7
            p020ai.r.b(r11)
            return r7
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            java.lang.Object r7 = r0.L$2
            r9 = r7
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r9 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            java.lang.Long r8 = (java.lang.Long) r8
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r7 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r7
            p020ai.r.b(r11)
            goto L60
        L48:
            p020ai.r.b(r11)
            java.util.Objects.toString(r9)
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r11 = r7.requestExecutor
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r11 = r11.execute(r8, r9, r10, r0)
            if (r11 != r1) goto L60
            goto L119
        L60:
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r11 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r11
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "action: "
            r10.<init>(r2)
            r10.append(r9)
            java.lang.String r9 = ", response: "
            r10.append(r9)
            r10.append(r11)
            java.lang.String r9 = r10.toString()
            r7.latestLeaseResponse = r9
            r11.getDidEndLease()
            r11.getFailureType()
            r11.getStatus()
            r11.getHttpStatusCode()
            r11.getLeaseDurationInSeconds()
            java.lang.String r9 = r11.getSubKeyBag()
            if (r9 == 0) goto L98
            int r9 = r9.length()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
        L98:
            java.lang.String r9 = r11.getKeyBag()
            if (r9 == 0) goto La7
            int r9 = r9.length()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
        La7:
            java.util.List r9 = r11.getPlaybackItemList()
            if (r9 == 0) goto Lb6
            int r9 = r9.size()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
        Lb6:
            boolean r9 = r11.getDidEndLease()
            if (r9 == 0) goto Le0
            java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener> r9 = r7.listeners
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        Lc4:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Le0
            java.lang.Object r10 = r9.next()
            com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener r10 = (com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener) r10
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r2 = r11.getError()
            if (r2 == 0) goto Ldb
            int r2 = r2.getErrorCode()
            goto Ldc
        Ldb:
            r2 = 0
        Ldc:
            r10.onLeaseEnded(r2)
            goto Lc4
        Le0:
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r9 = r11.getError()
            r10 = 0
            if (r9 == 0) goto L10b
            java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener> r2 = r7.listeners
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lef:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L10b
            java.lang.Object r4 = r2.next()
            com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener r4 = (com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener) r4
            int r5 = r9.getErrorCode()
            if (r8 == 0) goto L106
            java.lang.String r6 = r8.toString()
            goto L107
        L106:
            r6 = r10
        L107:
            r4.onError(r5, r6)
            goto Lef
        L10b:
            r0.L$0 = r11
            r0.L$1 = r10
            r0.L$2 = r10
            r0.label = r3
            java.lang.Object r7 = r7.handleOfflineSlotRequest(r11, r0)
            if (r7 != r1) goto L11a
        L119:
            return r1
        L11a:
            return r11
    }

    public static /* synthetic */ java.lang.Object executeLeaseRequest$default(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r0, java.lang.Long r1, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r2, java.lang.String r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r3 = 0
        L5:
            java.lang.Object r0 = r0.executeLeaseRequest(r1, r2, r3, r4)
            return r0
    }

    private final java.lang.String getLeaseInfo() {
            r6 = this;
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$Companion r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.Companion
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.getInstance()
            int r0 = r0.fairplaySubscriptionStatus()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            boolean r2 = r6._refreshesAutomatically
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "refreshesAutomatically="
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.append(r2)
            long r2 = r6.leaseExpirationTimePoint
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ", leaseExpiration="
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.append(r2)
            long r2 = r6.nextRefreshTimePoint
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ", nextRefresh="
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.append(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = ", fairplaySubscriptionStatus="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.append(r0)
            java.lang.String r6 = r6.latestLeaseResponse
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = ", latestLeaseResponse="
            r0.<init>(r2)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            return r6
    }

    private final void handleAssetError(com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r7, com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset r8) {
            r6 = this;
            int r0 = r7.getErrorCode()
            java.lang.String r7 = r7.getDescription()
            r1 = -2
            r2 = 3770(0xeba, float:5.283E-42)
            if (r0 == r1) goto L88
            r1 = -1
            if (r0 == r1) goto L75
            r1 = 2
            if (r0 == r1) goto L5d
            if (r0 == r2) goto L3a
            com.apple.android.music.playback.model.InvalidAssetException r6 = new com.apple.android.music.playback.model.InvalidAssetException
            long r3 = r8.getItemId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid asset response: "
            r1.<init>(r5)
            r1.append(r3)
            java.lang.String r3 = " errorCode: "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = " errorMessage: "
            java.lang.String r1 = J3.B.a(r1, r3, r7)
            r6.<init>(r1)
            p080dc.c.c(r6)
            goto L9a
        L3a:
            r8.getItemId()
            java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener> r6 = r6.listeners
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L45:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L9a
            java.lang.Object r1 = r6.next()
            com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener r1 = (com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener) r1
            long r3 = r8.getItemId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.onError(r0, r3)
            goto L45
        L5d:
            Nj.r r6 = r8.getResult()
            android.os.OperationCanceledException r7 = new android.os.OperationCanceledException
            java.lang.String r8 = "Asset Request was cancelled."
            r7.<init>(r8)
            ai.q$a r7 = p020ai.r.a(r7)
            ai.q r8 = new ai.q
            r8.<init>(r7)
            r6.u(r8)
            return
        L75:
            com.apple.android.music.playback.model.InvalidAssetSongListException r6 = new com.apple.android.music.playback.model.InvalidAssetSongListException
            long r3 = r8.getItemId()
            java.lang.String r1 = "Invalid asset SONG LIST for response: "
            java.lang.String r1 = C3.J.b(r3, r1)
            r6.<init>(r1)
            p080dc.c.c(r6)
            goto L9a
        L88:
            com.apple.android.music.playback.model.InvalidAssetFlavorListException r6 = new com.apple.android.music.playback.model.InvalidAssetFlavorListException
            long r3 = r8.getItemId()
            java.lang.String r1 = "Invalid asset FLAVOR LIST for response: "
            java.lang.String r1 = C3.J.b(r3, r1)
            r6.<init>(r1)
            p080dc.c.c(r6)
        L9a:
            Nj.r r6 = r8.getResult()
            if (r0 != r2) goto La8
            com.apple.android.music.playback.model.ErrorConditionException r7 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r8 = "PLAYBACK_ERRORCODE_AGE_VERIFICATION_REQUIRED"
            r7.<init>(r8, r0)
            goto Lc4
        La8:
            java.lang.Exception r8 = new java.lang.Exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Lease error: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " - "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r8.<init>(r7)
            r7 = r8
        Lc4:
            ai.q$a r7 = p020ai.r.a(r7)
            ai.q r8 = new ai.q
            r8.<init>(r7)
            r6.u(r8)
            return
    }

    private final void handleCancelPending() {
            r0 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r0.operationSequence
            r0.get()
            return
    }

    private final void handleEndLease() {
            r2 = this;
            Nj.r0 r0 = r2.autoRefreshJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r2.autoRefreshJob = r1
            r0 = -9223372036854775808
            r2.leaseExpirationTimePoint = r0
            r2.nextRefreshTimePoint = r0
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r2 = r2.requestExecutor
            r2.stopSubscriptionLease()
            return
    }

    private final java.lang.Object handleOfflineSlotRequest(com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38601
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L49
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            java.lang.Boolean r5 = r5.getOfflineSlotAvailable()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L4b
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r4 = r4.requestExecutor
            r0.label = r3
            java.lang.Object r6 = r4.getSubscriptionStatus(r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            java.lang.Integer r6 = (java.lang.Integer) r6
        L4b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private final java.lang.Object handleRefreshNow(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38611
            if (r0 == 0) goto L14
            r0 = r9
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRefreshNow$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRefreshNow$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRefreshNow$1
            r0.<init>(r8, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r5.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r8 = r5.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r8 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r8
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L65
            goto L4b
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            p020ai.r.b(r9)
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r3 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Renew     // Catch: java.lang.Exception -> L65
            r5.L$0 = r8     // Catch: java.lang.Exception -> L65
            r5.label = r2     // Catch: java.lang.Exception -> L65
            r2 = 0
            r4 = 0
            r6 = 4
            r7 = 0
            r1 = r8
            java.lang.Object r9 = executeLeaseRequest$default(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L65
            if (r9 != r0) goto L4a
            return r0
        L4a:
            r8 = r1
        L4b:
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r9 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r9     // Catch: java.lang.Exception -> L65
            boolean r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImplKt.isSuccessful(r9)     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L6a
            double r0 = r9.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L65
            r8.updateLeaseExpiration(r0)     // Catch: java.lang.Exception -> L65
            double r0 = r9.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L65
            r8.scheduleAutoRefreshIfNeeded(r0)     // Catch: java.lang.Exception -> L65
            r9.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L65
            goto L6a
        L65:
            r0 = move-exception
            r8 = r0
            r8.getMessage()
        L6a:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private final void handleRelease() {
            r2 = this;
            r0 = 1
            r2.released = r0
            Nj.r0 r0 = r2.autoRefreshJob
            r1 = 0
            if (r0 == 0) goto Lb
            r0.a(r1)
        Lb:
            r2.autoRefreshJob = r1
            java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener> r2 = r2.listeners
            r2.clear()
            return
    }

    private final java.lang.Object handleRequestAsset(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            boolean r0 = r10 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38621
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestAsset$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38621) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestAsset$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestAsset$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r8 = r0.L$1
            r9 = r8
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r9 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r9
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r8 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r8
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L30
            goto L67
        L30:
            r0 = move-exception
            r8 = r0
            goto Lf1
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            p020ai.r.b(r10)
            r9.getItemId()
            boolean r10 = r9.getForceLeaseAcquisition()     // Catch: java.lang.Exception -> L30
            if (r10 == 0) goto L4b
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r10 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Begin     // Catch: java.lang.Exception -> L30
            goto L4d
        L4b:
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r10 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Renew     // Catch: java.lang.Exception -> L30
        L4d:
            long r4 = r9.getItemId()     // Catch: java.lang.Exception -> L30
            java.lang.Long r2 = new java.lang.Long     // Catch: java.lang.Exception -> L30
            r2.<init>(r4)     // Catch: java.lang.Exception -> L30
            java.lang.String r4 = r9.getPlaybackQueryParams()     // Catch: java.lang.Exception -> L30
            r0.L$0 = r8     // Catch: java.lang.Exception -> L30
            r0.L$1 = r9     // Catch: java.lang.Exception -> L30
            r0.label = r3     // Catch: java.lang.Exception -> L30
            java.lang.Object r10 = r8.executeLeaseRequest(r2, r10, r4, r0)     // Catch: java.lang.Exception -> L30
            if (r10 != r1) goto L67
            return r1
        L67:
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r10 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r10     // Catch: java.lang.Exception -> L30
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = r10.getError()     // Catch: java.lang.Exception -> L30
            if (r0 == 0) goto L75
            r8.handleAssetError(r0, r9)     // Catch: java.lang.Exception -> L30
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L30
            return r8
        L75:
            java.util.List r0 = r10.getPlaybackItemList()     // Catch: java.lang.Exception -> L30
            r1 = 0
            if (r0 == 0) goto L9e
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> L30
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L30
        L82:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Exception -> L30
            if (r2 == 0) goto L9c
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Exception -> L30
            r3 = r2
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r3 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem) r3     // Catch: java.lang.Exception -> L30
            long r3 = r3.getSongId()     // Catch: java.lang.Exception -> L30
            long r5 = r9.getItemId()     // Catch: java.lang.Exception -> L30
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L82
            r1 = r2
        L9c:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r1 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem) r1     // Catch: java.lang.Exception -> L30
        L9e:
            if (r1 != 0) goto Lb3
            r9.getItemId()     // Catch: java.lang.Exception -> L30
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r2 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition     // Catch: java.lang.Exception -> L30
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r3 = -1
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L30
            r8.handleAssetError(r2, r9)     // Catch: java.lang.Exception -> L30
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L30
            return r8
        Lb3:
            java.util.List r0 = r9.getFlavors()     // Catch: java.lang.Exception -> L30
            java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L30
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r8.resolveMediaAsset(r9, r1)     // Catch: java.lang.Exception -> L30
            if (r0 != 0) goto Ld0
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r1 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition     // Catch: java.lang.Exception -> L30
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r2 = -2
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L30
            r8.handleAssetError(r1, r9)     // Catch: java.lang.Exception -> L30
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L30
            return r8
        Ld0:
            boolean r1 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImplKt.isSuccessful(r10)     // Catch: java.lang.Exception -> L30
            if (r1 == 0) goto Le4
            double r1 = r10.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L30
            r8.updateLeaseExpiration(r1)     // Catch: java.lang.Exception -> L30
            double r1 = r10.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L30
            r8.scheduleAutoRefreshIfNeeded(r1)     // Catch: java.lang.Exception -> L30
        Le4:
            Nj.r r8 = r9.getResult()     // Catch: java.lang.Exception -> L30
            ai.q r10 = new ai.q     // Catch: java.lang.Exception -> L30
            r10.<init>(r0)     // Catch: java.lang.Exception -> L30
            r8.u(r10)     // Catch: java.lang.Exception -> L30
            goto L104
        Lf1:
            r8.getMessage()
            Nj.r r9 = r9.getResult()
            ai.q$a r8 = p020ai.r.a(r8)
            ai.q r10 = new ai.q
            r10.<init>(r8)
            r9.u(r10)
        L104:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private final java.lang.Object handleRequestLease(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38631
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r8 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease) r8
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r7 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L30
            goto L62
        L30:
            r7 = move-exception
            goto L87
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            p020ai.r.b(r9)
            r8.getForceLeaseAcquisition()
            boolean r9 = r8.getForceLeaseAcquisition()     // Catch: java.lang.Exception -> L30
            if (r9 == 0) goto L49
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r9 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Begin     // Catch: java.lang.Exception -> L30
            goto L4b
        L49:
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r9 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Renew     // Catch: java.lang.Exception -> L30
        L4b:
            long r4 = r7.mo21getAutomaticRefreshTimeoutUwyO8pc()     // Catch: java.lang.Exception -> L30
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$response$1 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$handleRequestLease$response$1     // Catch: java.lang.Exception -> L30
            r6 = 0
            r2.<init>(r7, r9, r6)     // Catch: java.lang.Exception -> L30
            r0.L$0 = r7     // Catch: java.lang.Exception -> L30
            r0.L$1 = r8     // Catch: java.lang.Exception -> L30
            r0.label = r3     // Catch: java.lang.Exception -> L30
            java.lang.Object r9 = Nj.S0.c(r4, r2, r0)     // Catch: java.lang.Exception -> L30
            if (r9 != r1) goto L62
            return r1
        L62:
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r9 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r9     // Catch: java.lang.Exception -> L30
            boolean r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImplKt.isSuccessful(r9)     // Catch: java.lang.Exception -> L30
            if (r0 == 0) goto L78
            double r1 = r9.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L30
            r7.updateLeaseExpiration(r1)     // Catch: java.lang.Exception -> L30
            double r1 = r9.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L30
            r7.scheduleAutoRefreshIfNeeded(r1)     // Catch: java.lang.Exception -> L30
        L78:
            r9.getLeaseDurationInSeconds()     // Catch: java.lang.Exception -> L30
            Nj.r r7 = r8.getResult()     // Catch: java.lang.Exception -> L30
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L30
            r7.u(r9)     // Catch: java.lang.Exception -> L30
            goto L93
        L87:
            r7.getMessage()
            Nj.r r7 = r8.getResult()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.u(r8)
        L93:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private final void handleSetAutoRefresh(boolean r5) {
            r4 = this;
            r4._refreshesAutomatically = r5
            if (r5 != 0) goto Lf
            Nj.r0 r5 = r4.autoRefreshJob
            r0 = 0
            if (r5 == 0) goto Lc
            r5.a(r0)
        Lc:
            r4.autoRefreshJob = r0
            return
        Lf:
            long r0 = r4.nextRefreshTimePoint
            long r2 = java.lang.System.currentTimeMillis()
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L1c
            r4.scheduleAutoRefresh()
        L1c:
            return
    }

    private final boolean isLeaseExpired() {
            r6 = this;
            long r0 = r6.leaseExpirationTimePoint
            r2 = -9223372036854775808
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto La
            return r1
        La:
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r6.leaseExpirationTimePoint
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L15
            return r1
        L15:
            r6 = 0
            return r6
    }

    private final boolean playbackItemHasHlsAsset(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r1) {
            r0 = this;
            if (r1 == 0) goto L38
            java.lang.String r0 = r1.getHlsPlaylistUrl()
            if (r0 == 0) goto L38
            int r0 = r0.length()
            if (r0 != 0) goto Lf
            goto L38
        Lf:
            java.lang.String r0 = r1.getHlsKeyServerUrl()
            if (r0 == 0) goto L38
            int r0 = r0.length()
            if (r0 != 0) goto L1c
            goto L38
        L1c:
            java.lang.String r0 = r1.getHlsKeyCertUrl()
            if (r0 == 0) goto L38
            int r0 = r0.length()
            if (r0 != 0) goto L29
            goto L38
        L29:
            java.lang.String r0 = r1.getKeyServerProtocolType()
            if (r0 == 0) goto L38
            int r0 = r0.length()
            if (r0 != 0) goto L36
            goto L38
        L36:
            r0 = 1
            return r0
        L38:
            r0 = 0
            return r0
    }

    private final java.lang.Object processOperations(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r12 = this;
            boolean r0 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38641
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$processOperations$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.C38641) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$processOperations$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$processOperations$1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L76
            if (r2 == r6) goto L66
            if (r2 == r5) goto L54
            if (r2 == r4) goto L47
            if (r2 != r3) goto L3f
            java.lang.Object r12 = r0.L$2
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r12 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation) r12
            java.lang.Object r2 = r0.L$1
            Pj.j r2 = (Pj.j) r2
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r7 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r7
            goto L60
        L39:
            r13 = move-exception
            r11 = r2
            r2 = r0
            r0 = r11
            goto L1ab
        L3f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L47:
            java.lang.Object r12 = r0.L$2
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r12 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation) r12
            java.lang.Object r2 = r0.L$1
            Pj.j r2 = (Pj.j) r2
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r7 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r7
            goto L60
        L54:
            java.lang.Object r12 = r0.L$2
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r12 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation) r12
            java.lang.Object r2 = r0.L$1
            Pj.j r2 = (Pj.j) r2
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r7 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r7
        L60:
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L39
            r13 = r2
            goto L1bd
        L66:
            java.lang.Object r12 = r0.L$1
            Pj.j r12 = (Pj.j) r12
            java.lang.Object r2 = r0.L$0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl) r2
            p020ai.r.b(r13)
            r11 = r0
            r0 = r12
            r12 = r2
        L74:
            r2 = r11
            goto L94
        L76:
            p020ai.r.b(r13)
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r13 = r12.operations
            Pj.j r13 = r13.iterator()
        L7f:
            r0.L$0 = r12
            r0.L$1 = r13
            r2 = 0
            r0.L$2 = r2
            r0.label = r6
            java.lang.Object r2 = r13.a(r0)
            if (r2 != r1) goto L90
            goto L150
        L90:
            r11 = r0
            r0 = r13
            r13 = r2
            goto L74
        L94:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L1c0
            java.lang.Object r13 = r0.next()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r13 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation) r13
            boolean r7 = r12.released
            if (r7 == 0) goto Lbc
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.Release
            if (r7 != 0) goto Lbc
            java.lang.Class r7 = r13.getClass()
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
            vi.d r7 = r8.b(r7)
            r7.i()
            r12.completeWithReleased(r13)
            goto L1a1
        Lbc:
            java.lang.Class r7 = r13.getClass()     // Catch: java.lang.Exception -> L10f
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a     // Catch: java.lang.Exception -> L10f
            vi.d r7 = r8.b(r7)     // Catch: java.lang.Exception -> L10f
            r7.i()     // Catch: java.lang.Exception -> L10f
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L128
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r7     // Catch: java.lang.Exception -> L10f
            long r7 = r7.getSequence()     // Catch: java.lang.Exception -> L10f
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L116
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r7     // Catch: java.lang.Exception -> L10f
            long r7 = r7.getSequence()     // Catch: java.lang.Exception -> L10f
            long r9 = r12.cancelBeforeSequence     // Catch: java.lang.Exception -> L10f
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 > 0) goto L116
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r7     // Catch: java.lang.Exception -> L10f
            r7.getSequence()     // Catch: java.lang.Exception -> L10f
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r7     // Catch: java.lang.Exception -> L10f
            r7.getItemId()     // Catch: java.lang.Exception -> L10f
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r7     // Catch: java.lang.Exception -> L10f
            Nj.r r7 = r7.getResult()     // Catch: java.lang.Exception -> L10f
            android.os.OperationCanceledException r8 = new android.os.OperationCanceledException     // Catch: java.lang.Exception -> L10f
            java.lang.String r9 = "Cancelled by cancelAllAssetRequests"
            r8.<init>(r9)     // Catch: java.lang.Exception -> L10f
            ai.q$a r8 = p020ai.r.a(r8)     // Catch: java.lang.Exception -> L10f
            ai.q r9 = new ai.q     // Catch: java.lang.Exception -> L10f
            r9.<init>(r8)     // Catch: java.lang.Exception -> L10f
            r7.u(r9)     // Catch: java.lang.Exception -> L10f
            goto L1a1
        L10f:
            r7 = move-exception
            r11 = r7
            r7 = r12
            r12 = r13
            r13 = r11
            goto L1ab
        L116:
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r7     // Catch: java.lang.Exception -> L10f
            r2.L$0 = r12     // Catch: java.lang.Exception -> L10f
            r2.L$1 = r0     // Catch: java.lang.Exception -> L10f
            r2.L$2 = r13     // Catch: java.lang.Exception -> L10f
            r2.label = r5     // Catch: java.lang.Exception -> L10f
            java.lang.Object r13 = r12.handleRequestAsset(r7, r2)     // Catch: java.lang.Exception -> L10f
            if (r13 != r1) goto L1a1
            goto L150
        L128:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L13e
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease) r7     // Catch: java.lang.Exception -> L10f
            r2.L$0 = r12     // Catch: java.lang.Exception -> L10f
            r2.L$1 = r0     // Catch: java.lang.Exception -> L10f
            r2.L$2 = r13     // Catch: java.lang.Exception -> L10f
            r2.label = r4     // Catch: java.lang.Exception -> L10f
            java.lang.Object r13 = r12.handleRequestLease(r7, r2)     // Catch: java.lang.Exception -> L10f
            if (r13 != r1) goto L1a1
            goto L150
        L13e:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RefreshNow     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L151
            r2.L$0 = r12     // Catch: java.lang.Exception -> L10f
            r2.L$1 = r0     // Catch: java.lang.Exception -> L10f
            r2.L$2 = r13     // Catch: java.lang.Exception -> L10f
            r2.label = r3     // Catch: java.lang.Exception -> L10f
            java.lang.Object r13 = r12.handleRefreshNow(r2)     // Catch: java.lang.Exception -> L10f
            if (r13 != r1) goto L1a1
        L150:
            return r1
        L151:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L160
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh) r7     // Catch: java.lang.Exception -> L10f
            boolean r7 = r7.getEnabled()     // Catch: java.lang.Exception -> L10f
            r12.handleSetAutoRefresh(r7)     // Catch: java.lang.Exception -> L10f
            goto L1a1
        L160:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.EndLease     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L168
            r12.handleEndLease()     // Catch: java.lang.Exception -> L10f
            goto L1a1
        L168:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.CancelPending     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L170
            r12.handleCancelPending()     // Catch: java.lang.Exception -> L10f
            goto L1a1
        L170:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L183
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo) r7     // Catch: java.lang.Exception -> L10f
            Nj.r r7 = r7.getResult()     // Catch: java.lang.Exception -> L10f
            java.lang.String r8 = r12.getLeaseInfo()     // Catch: java.lang.Exception -> L10f
            r7.u(r8)     // Catch: java.lang.Exception -> L10f
            goto L1a1
        L183:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L19a
            r7 = r13
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r7 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired) r7     // Catch: java.lang.Exception -> L10f
            Nj.r r7 = r7.getResult()     // Catch: java.lang.Exception -> L10f
            boolean r8 = r12.isLeaseExpired()     // Catch: java.lang.Exception -> L10f
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Exception -> L10f
            r7.u(r8)     // Catch: java.lang.Exception -> L10f
            goto L1a1
        L19a:
            boolean r7 = r13 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.Release     // Catch: java.lang.Exception -> L10f
            if (r7 == 0) goto L1a5
            r12.handleRelease()     // Catch: java.lang.Exception -> L10f
        L1a1:
            r13 = r0
            r0 = r2
            goto L7f
        L1a5:
            ai.n r7 = new ai.n     // Catch: java.lang.Exception -> L10f
            r7.<init>()     // Catch: java.lang.Exception -> L10f
            throw r7     // Catch: java.lang.Exception -> L10f
        L1ab:
            java.lang.Class r8 = r12.getClass()
            kotlin.jvm.internal.H r9 = kotlin.jvm.internal.G.f62970a
            vi.d r8 = r9.b(r8)
            r8.i()
            r7.completeWithError(r12, r13)
            r13 = r0
            r0 = r2
        L1bd:
            r12 = r7
            goto L7f
        L1c0:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    private final com.apple.android.music.playback.model.MediaAssetInfo resolveMediaAsset(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset r5, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r6) {
            r4 = this;
            java.util.List r0 = r5.getFlavors()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "hls"
            r3 = 1
            boolean r2 = Gj.w.y(r1, r2, r3)
            if (r2 == 0) goto L2c
            boolean r2 = r4.playbackItemHasHlsAsset(r6)
            if (r2 == 0) goto L2c
            long r0 = r5.getItemId()
            com.apple.android.music.playback.model.MediaAssetInfo r4 = r4.createHlsMediaAssetInfo(r0, r6)
            return r4
        L2c:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r1 = r6.assetForFlavor(r1)
            if (r1 == 0) goto L8
            long r5 = r5.getItemId()
            com.apple.android.music.playback.model.MediaAssetInfo r4 = r4.createMediaAssetInfo(r5, r1)
            return r4
        L3b:
            java.util.List r6 = r6.getAssets()
            if (r6 == 0) goto L53
            r0 = 0
            java.lang.Object r6 = p042bi.v.e0(r0, r6)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r6 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset) r6
            if (r6 == 0) goto L53
            long r0 = r5.getItemId()
            com.apple.android.music.playback.model.MediaAssetInfo r4 = r4.createMediaAssetInfo(r0, r6)
            return r4
        L53:
            r5.getItemId()
            r4 = 0
            return r4
    }

    private final void scheduleAutoRefresh() {
            r6 = this;
            Nj.r0 r0 = r6.autoRefreshJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            long r2 = r6.nextRefreshTimePoint
            long r4 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r4
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L16
            return
        L16:
            Nj.G r0 = r6.scope
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1 r4 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$scheduleAutoRefresh$1
            r4.<init>(r2, r6, r1)
            r2 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r4, r2)
            r6.autoRefreshJob = r0
            return
    }

    private final void scheduleAutoRefreshIfNeeded(double r6) {
            r5 = this;
            boolean r0 = r5._refreshesAutomatically
            if (r0 != 0) goto L5
            return
        L5:
            double r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl.DBL_EPSILON
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = -9223372036854775808
            if (r0 > 0) goto L10
            r5.nextRefreshTimePoint = r1
            return
        L10:
            double r3 = r5.leaseExpirationBufferSeconds
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 > 0) goto L20
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r6 = r5.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RefreshNow r7 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RefreshNow.INSTANCE
            r6.e(r7)
            r5.nextRefreshTimePoint = r1
            return
        L20:
            long r0 = java.lang.System.currentTimeMillis()
            double r2 = r5.leaseExpirationBufferSeconds
            double r6 = r6 - r2
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r6 = r6 * r2
            long r6 = (long) r6
            long r0 = r0 + r6
            r5.nextRefreshTimePoint = r0
            r5.scheduleAutoRefresh()
            return
    }

    private final void updateLeaseExpiration(double r5) {
            r4 = this;
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L9
            r5 = -9223372036854775808
            goto L13
        L9:
            long r0 = java.lang.System.currentTimeMillis()
            long r5 = (long) r5
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r5 = r5 * r2
            long r5 = r5 + r0
        L13:
            r4.leaseExpirationTimePoint = r5
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void addListener(com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener> r1 = r1.listeners
            r1.add(r2)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: beginLease-8Mi8wO0 */
    public java.lang.Object mo19beginLease8Mi8wO0(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r2, long r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r5) {
            r1 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$beginLease$2 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$beginLease$2
            r0 = 0
            r2.<init>(r1, r0)
            java.lang.Object r1 = Nj.S0.c(r3, r2, r5)
            return r1
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void cancelAllAssetRequests() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r2.operationSequence
            long r0 = r0.get()
            r2.cancelBeforeSequence = r0
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r2 = r2.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$CancelPending r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.CancelPending.INSTANCE
            r2.e(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void endLease() {
            r1 = this;
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r1 = r1.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$EndLease r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.EndLease.INSTANCE
            r1.e(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: getAsset-8Mi8wO0 */
    public java.lang.Object mo20getAsset8Mi8wO0(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r3, long r4, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r6) {
            r2 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$getAsset$2
            r1 = 0
            r0.<init>(r2, r3, r1)
            java.lang.Object r2 = Nj.S0.c(r4, r0, r6)
            return r2
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: getAutomaticRefreshTimeout-UwyO8pc */
    public long mo21getAutomaticRefreshTimeoutUwyO8pc() {
            r2 = this;
            long r0 = r2.automaticRefreshTimeout
            return r0
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public java.lang.String getCurrentLeaseInformation() {
            r0 = this;
            java.lang.String r0 = r0.getLeaseInfo()
            return r0
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public long getNextSequence() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLong r2 = r2.operationSequence
            long r0 = r2.incrementAndGet()
            return r0
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: refreshLease-8Mi8wO0 */
    public java.lang.Object mo22refreshLease8Mi8wO0(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseMessage r2, long r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r5) {
            r1 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$refreshLease$2 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$refreshLease$2
            r0 = 0
            r2.<init>(r1, r0)
            java.lang.Object r1 = Nj.S0.c(r3, r2, r5)
            return r1
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public boolean refreshesAutomatically() {
            r0 = this;
            boolean r0 = r0._refreshesAutomatically
            return r0
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void release() {
            r2 = this;
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r0 = r2.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$Release r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.Release.INSTANCE
            r0.e(r1)
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r2 = r2.operations
            r0 = 0
            r2.H(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void removeListener(com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession$Listener> r1 = r1.listeners
            r1.remove(r2)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    /* JADX INFO: renamed from: setAutomaticRefreshTimeout-LRDsOJo */
    public void mo23setAutomaticRefreshTimeoutLRDsOJo(long r1) {
            r0 = this;
            r0.automaticRefreshTimeout = r1
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void setRefreshesAutomatically(boolean r2) {
            r1 = this;
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r1 = r1.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh
            r0.<init>(r2)
            r1.e(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession
    public void start() {
            r3 = this;
            Nj.G r0 = r3.scope
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1 r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl$start$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
