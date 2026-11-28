package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001hB)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ3\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\u001f\u0010#J\u0019\u0010%\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010,J\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020\u001aH\u0016¢\u0006\u0004\b2\u0010\u001cJ\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\rH\u0016¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u0010\u001cJ\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u0010/J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u0002092\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b@\u0010>J!\u0010A\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bA\u0010>J\u0017\u0010D\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bF\u0010&J\u0017\u0010H\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\bH\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010IR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020B0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010T\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010V\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010UR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000b0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010g¨\u0006i"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "requestExecutor", "", "leaseExpirationBufferSeconds", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;)V", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;", "listener", "", "addListener", "(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V", "removeListener", "", "itemId", "", "playbackQueryParams", "", "desiredFlavorTypes", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "requestAsset", "(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "", "shouldForceLeaseAcquisition", "()Z", "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;", "playbackInitiationMode", "setPlaybackInitiationMode", "(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "mediaItem", "(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V", "storeId", "requestLeaseAwait", "(Ljava/lang/String;)Z", "Ljava/lang/Runnable;", "runnable", "requestLeaseAsync", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "resetPlaybackInitiationMode", "()V", "refreshAutomatically", "refreshLeaseAutomatically", "(Z)V", "cancelPendingAssetRequests", "endLease", "isCurrentLeaseExpired", "getCurrentLeaseInformation", "()Ljava/lang/String;", "release", "isLeaseInProgress", "inProgress", "setLeaseInProgress", "", "errorCode", "onLeaseEnded", "(I)V", "onError", "(ILjava/lang/String;)V", "failureType", "notifyLeaseErrorCondition", "notifyLeaseEnded", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "operation", "tryQueue", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z", "requestLease", "acquisition", "notifyLeaseAcquisitionState", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "Ljava/lang/Double;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "released", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LPj/h;", "operations", "LPj/h;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "forwardingLeaseExecutor", "Ljava/util/concurrent/ExecutorService;", "leaseExecutor", "LNj/i0;", "leaseDispatcher", "LNj/i0;", "LNj/D;", "leaseExceptionHandler", "LNj/D;", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "session", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "", "listeners", "Ljava/util/Set;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackLeaseManagerImpl implements com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager, com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener {
    public static final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.Companion Companion = null;
    private static final java.lang.String TAG = "SVPlaybackLeaseManager";
    private final java.util.concurrent.ExecutorService forwardingLeaseExecutor;
    private final Nj.AbstractC1704i0 leaseDispatcher;
    private final Nj.D leaseExceptionHandler;
    private final java.util.concurrent.ExecutorService leaseExecutor;
    private final java.lang.Double leaseExpirationBufferSeconds;
    private final java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener> listeners;
    private final Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> operations;
    private final java.util.concurrent.atomic.AtomicReference<com.apple.android.music.playback.model.PlaybackInitiationMode> playbackInitiationMode;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final java.util.concurrent.atomic.AtomicBoolean released;
    private final com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor requestExecutor;
    private final Nj.G scope;
    private final com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession session;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$Companion;", "", "<init>", "()V", "TAG", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1", f = "PlaybackLeaseManagerImpl.kt", l = {371}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
        final /* synthetic */ Nj.r<java.lang.String> $result;
        int label;

        public AnonymousClass1(Nj.r<java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.$result = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1 r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1
                Nj.r<java.lang.String> r0 = r0.$result
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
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
                p020ai.r.b(r4)     // Catch: java.util.concurrent.CancellationException -> L26
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Nj.r<java.lang.String> r4 = r3.$result     // Catch: java.util.concurrent.CancellationException -> L26
                r3.label = r2     // Catch: java.util.concurrent.CancellationException -> L26
                java.lang.Object r4 = r4.l(r3)     // Catch: java.util.concurrent.CancellationException -> L26
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.String r4 = (java.lang.String) r4     // Catch: java.util.concurrent.CancellationException -> L26
                return r4
            L26:
                java.lang.String r3 = ""
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1", f = "PlaybackLeaseManagerImpl.kt", l = {343}, m = "invokeSuspend")
    public static final class C38571 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        final /* synthetic */ Nj.r<java.lang.Boolean> $result;
        int label;

        public C38571(Nj.r<java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.C38571> r2) {
                r0 = this;
                r0.$result = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1 r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1
                Nj.r<java.lang.Boolean> r0 = r0.$result
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.C38571) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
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
                p020ai.r.b(r4)     // Catch: java.util.concurrent.CancellationException -> L29
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Nj.r<java.lang.Boolean> r4 = r3.$result     // Catch: java.util.concurrent.CancellationException -> L29
                r3.label = r2     // Catch: java.util.concurrent.CancellationException -> L29
                java.lang.Object r4 = r4.l(r3)     // Catch: java.util.concurrent.CancellationException -> L29
                if (r4 != r0) goto L23
                return r0
            L23:
                java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.util.concurrent.CancellationException -> L29
                boolean r2 = r4.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L29
            L29:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/model/MediaAssetInfo;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1", f = "PlaybackLeaseManagerImpl.kt", l = {184}, m = "invokeSuspend")
    public static final class C38581 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaAssetInfo>, java.lang.Object> {
        final /* synthetic */ Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> $result;
        int label;

        public C38581(Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.C38581> r2) {
                r0 = this;
                r0.$result = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1 r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r0 = r0.$result
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaAssetInfo> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.C38581) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaAssetInfo> r2) {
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
                p020ai.r.b(r4)     // Catch: java.util.concurrent.CancellationException -> L2d
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r4 = r3.$result     // Catch: java.util.concurrent.CancellationException -> L2d
                r3.label = r2     // Catch: java.util.concurrent.CancellationException -> L2d
                java.lang.Object r4 = r4.l(r3)     // Catch: java.util.concurrent.CancellationException -> L2d
                if (r4 != r0) goto L23
                return r0
            L23:
                ai.q r4 = (p020ai.q) r4     // Catch: java.util.concurrent.CancellationException -> L2d
                java.lang.Object r3 = r4.f29111a     // Catch: java.util.concurrent.CancellationException -> L2d
                p020ai.r.b(r3)     // Catch: java.util.concurrent.CancellationException -> L2d
                com.apple.android.music.playback.model.MediaAssetInfo r3 = (com.apple.android.music.playback.model.MediaAssetInfo) r3     // Catch: java.util.concurrent.CancellationException -> L2d
                return r3
            L2d:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1", f = "PlaybackLeaseManagerImpl.kt", l = {280}, m = "invokeSuspend")
    public static final class C38591 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        final /* synthetic */ Nj.r<java.lang.Boolean> $result;
        final /* synthetic */ java.lang.String $storeId;
        int label;
        final /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl this$0;

        public C38591(java.lang.String r1, Nj.r<java.lang.Boolean> r2, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.C38591> r4) {
                r0 = this;
                r0.$storeId = r1
                r0.$result = r2
                r0.this$0 = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1 r3 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1
                java.lang.String r0 = r2.$storeId
                Nj.r<java.lang.Boolean> r1 = r2.$result
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r2 = r2.this$0
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1 r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.C38591) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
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
                int r1 = r4.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L16
                if (r1 != r3) goto Le
                p020ai.r.b(r5)     // Catch: java.util.concurrent.CancellationException -> L39
                goto L24
            Le:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L16:
                p020ai.r.b(r5)
                Nj.r<java.lang.Boolean> r5 = r4.$result     // Catch: java.util.concurrent.CancellationException -> L39
                r4.label = r3     // Catch: java.util.concurrent.CancellationException -> L39
                java.lang.Object r5 = r5.l(r4)     // Catch: java.util.concurrent.CancellationException -> L39
                if (r5 != r0) goto L24
                return r0
            L24:
                java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.util.concurrent.CancellationException -> L39
                boolean r5 = r5.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L39
                com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$Companion r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.Companion     // Catch: java.util.concurrent.CancellationException -> L39
                com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.getInstance()     // Catch: java.util.concurrent.CancellationException -> L39
                r0.fairplaySubscriptionStatus()     // Catch: java.util.concurrent.CancellationException -> L39
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r4 = r4.this$0     // Catch: java.util.concurrent.CancellationException -> L39
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.access$notifyLeaseAcquisitionState(r4, r5)     // Catch: java.util.concurrent.CancellationException -> L39
                r2 = r5
            L39:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
                return r4
        }
    }

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$Companion r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.Companion = r0
            return
    }

    public PlaybackLeaseManagerImpl(com.apple.android.music.playback.player.MediaPlayerContext r8) {
            r7 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r8, r0)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public PlaybackLeaseManagerImpl(com.apple.android.music.playback.player.MediaPlayerContext r8, com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r9) {
            r7 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r8, r0)
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public PlaybackLeaseManagerImpl(com.apple.android.music.playback.player.MediaPlayerContext r9, com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r10, java.lang.Double r11) {
            r8 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r9, r0)
            r8.<init>()
            r8.playerContext = r9
            r8.requestExecutor = r10
            r8.leaseExpirationBufferSeconds = r11
            java.util.concurrent.atomic.AtomicBoolean r9 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 0
            r9.<init>(r0)
            r8.released = r9
            r9 = 2147483647(0x7fffffff, float:NaN)
            r0 = 0
            r1 = 6
            Pj.c r3 = Pj.k.a(r9, r1, r0)
            r8.operations = r3
            com.apple.android.music.playback.player.kotlinlease.lease.a r9 = new com.apple.android.music.playback.player.kotlinlease.lease.a
            r9.<init>()
            java.util.concurrent.ExecutorService r9 = java.util.concurrent.Executors.newSingleThreadExecutor(r9)
            r8.forwardingLeaseExecutor = r9
            com.apple.android.music.playback.player.kotlinlease.lease.b r9 = new com.apple.android.music.playback.player.kotlinlease.lease.b
            r9.<init>()
            java.util.concurrent.ExecutorService r9 = java.util.concurrent.Executors.newSingleThreadExecutor(r9)
            r8.leaseExecutor = r9
            java.lang.String r0 = "leaseExecutor"
            kotlin.jvm.internal.l.f(r9, r0)
            Nj.j0 r0 = new Nj.j0
            r0.<init>(r9)
            r8.leaseDispatcher = r0
            Nj.D$a r9 = Nj.D.a.f13561a
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$special$$inlined$CoroutineExceptionHandler$1 r1 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$special$$inlined$CoroutineExceptionHandler$1
            r1.<init>(r9)
            r8.leaseExceptionHandler = r1
            Nj.L0 r9 = Gj.p.c()
            ei.e r9 = r0.plus(r9)
            ei.e r9 = r9.plus(r1)
            Uj.d r4 = Nj.H.a(r9)
            r8.scope = r4
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseSessionImpl
            if (r10 != 0) goto L68
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory r9 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutorFactory.INSTANCE
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r10 = r9.create()
        L68:
            r5 = r10
            if (r11 == 0) goto L71
            double r9 = r11.doubleValue()
        L6f:
            r6 = r9
            goto L77
        L71:
            r9 = 4636033603912859648(0x4056800000000000, double:90.0)
            goto L6f
        L77:
            r2.<init>(r3, r4, r5, r6)
            r8.session = r2
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.listeners = r9
            java.util.concurrent.atomic.AtomicReference r9 = new java.util.concurrent.atomic.AtomicReference
            com.apple.android.music.playback.model.PlaybackInitiationMode r10 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER
            r9.<init>(r10)
            r8.playbackInitiationMode = r9
            r2.addListener(r8)
            r2.start()
            return
    }

    public /* synthetic */ PlaybackLeaseManagerImpl(com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r3, java.lang.Double r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ java.lang.Thread a(java.lang.Runnable r0) {
            java.lang.Thread r0 = forwardingLeaseExecutor$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ void access$notifyLeaseAcquisitionState(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r0, boolean r1) {
            r0.notifyLeaseAcquisitionState(r1)
            return
    }

    public static /* synthetic */ void b(java.lang.String r0, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r1, java.lang.Runnable r2) {
            requestLeaseAsync$lambda$5(r0, r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Thread c(java.lang.Runnable r0) {
            java.lang.Thread r0 = leaseExecutor$lambda$3(r0)
            return r0
    }

    private static final java.lang.Thread forwardingLeaseExecutor$lambda$1(java.lang.Runnable r2) {
            java.lang.Thread r0 = new java.lang.Thread
            java.lang.String r1 = "Forwarding-LeaseManager-Worker"
            r0.<init>(r2, r1)
            r2 = 1
            r0.setDaemon(r2)
            return r0
    }

    private static final java.lang.Thread leaseExecutor$lambda$3(java.lang.Runnable r2) {
            java.lang.Thread r0 = new java.lang.Thread
            java.lang.String r1 = "LeaseManager-Worker"
            r0.<init>(r2, r1)
            r2 = 1
            r0.setDaemon(r2)
            return r0
    }

    private final void notifyLeaseAcquisitionState(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L1a
            java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener> r0 = r0.listeners
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener r1 = (com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener) r1
            r1.onLeaseAcquired()
            goto La
        L1a:
            return
    }

    private final boolean requestLease(java.lang.String r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<com.apple.android.music.playback.model.PlaybackInitiationMode> r0 = r3.playbackInitiationMode
            java.lang.Object r0 = r0.get()
            java.util.Objects.toString(r0)
            java.util.concurrent.atomic.AtomicReference<com.apple.android.music.playback.model.PlaybackInitiationMode> r0 = r3.playbackInitiationMode
            java.lang.Object r0 = r0.get()
            com.apple.android.music.playback.model.PlaybackInitiationMode r1 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER_RESTORATION
            if (r0 != r1) goto L14
            goto L47
        L14:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r3.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 == 0) goto L49
            boolean r0 = r3.shouldForceLeaseAcquisition()
            r3.resetPlaybackInitiationMode()
            Nj.s r1 = new Nj.s
            r1.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r2 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease
            r2.<init>(r0, r1)
            boolean r0 = r3.tryQueue(r2)
            if (r0 != 0) goto L34
            goto L47
        L34:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1 r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1     // Catch: java.lang.Exception -> L47
            r2 = 0
            r0.<init>(r4, r1, r3, r2)     // Catch: java.lang.Exception -> L47
            ei.f r3 = p108ei.f.f57341a     // Catch: java.lang.Exception -> L47
            java.lang.Object r3 = Nj.C1699g.d(r3, r0)     // Catch: java.lang.Exception -> L47
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Exception -> L47
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Exception -> L47
            return r3
        L47:
            r3 = 0
            return r3
        L49:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r3 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r3.<init>()
            throw r3
    }

    private static final void requestLeaseAsync$lambda$5(java.lang.String r0, com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r1, java.lang.Runnable r2) {
            r1.requestLease(r0)     // Catch: java.lang.Exception -> L9
            if (r2 == 0) goto Ld
            r2.run()     // Catch: java.lang.Exception -> L9
            goto Ld
        L9:
            r0 = move-exception
            r0.getMessage()
        Ld:
            return
    }

    private final boolean tryQueue(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation r1) {
            r0 = this;
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r0 = r0.operations
            java.lang.Object r0 = r0.e(r1)
            boolean r0 = r0 instanceof Pj.l.b
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void addListener(com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener> r1 = r1.listeners
            r1.add(r2)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void cancelPendingAssetRequests() {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession r0 = r0.session
            r0.cancelAllAssetRequests()
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void endLease() {
            r1 = this;
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r1 = r1.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$EndLease r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.EndLease.INSTANCE
            r1.e(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public java.lang.String getCurrentLeaseInformation() {
            r2 = this;
            Nj.s r0 = new Nj.s
            r0.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r1 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo
            r1.<init>(r0)
            boolean r2 = r2.tryQueue(r1)
            if (r2 != 0) goto L11
            goto L20
        L11:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1     // Catch: java.lang.Exception -> L20
            r1 = 0
            r2.<init>(r0, r1)     // Catch: java.lang.Exception -> L20
            ei.f r0 = p108ei.f.f57341a     // Catch: java.lang.Exception -> L20
            java.lang.Object r2 = Nj.C1699g.d(r0, r2)     // Catch: java.lang.Exception -> L20
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L20
            return r2
        L20:
            java.lang.String r2 = ""
            return r2
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean isCurrentLeaseExpired() {
            r2 = this;
            Nj.s r0 = new Nj.s
            r0.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r1 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired
            r1.<init>(r0)
            boolean r2 = r2.tryQueue(r1)
            if (r2 != 0) goto L11
            goto L24
        L11:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1 r2 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1     // Catch: java.lang.Exception -> L24
            r1 = 0
            r2.<init>(r0, r1)     // Catch: java.lang.Exception -> L24
            ei.f r0 = p108ei.f.f57341a     // Catch: java.lang.Exception -> L24
            java.lang.Object r2 = Nj.C1699g.d(r0, r2)     // Catch: java.lang.Exception -> L24
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L24
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L24
            return r2
        L24:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean isLeaseInProgress() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not Implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void notifyLeaseEnded(int r1, java.lang.String r2) {
            r0 = this;
            r0.onLeaseEnded(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void notifyLeaseErrorCondition(int r4, java.lang.String r5) {
            r3 = this;
            r0 = -3
            if (r4 == r0) goto L26
            r0 = -2
            if (r4 == r0) goto L24
            r0 = -1
            if (r4 == r0) goto L22
            r0 = 2002(0x7d2, float:2.805E-42)
            if (r4 == r0) goto L1f
            r0 = 2034(0x7f2, float:2.85E-42)
            if (r4 == r0) goto L1f
            r0 = 3063(0xbf7, float:4.292E-42)
            if (r4 == r0) goto L1d
            r0 = 3770(0xeba, float:5.283E-42)
            if (r4 == r0) goto L1b
            r4 = 1
            goto L27
        L1b:
            r4 = 7
            goto L27
        L1d:
            r4 = 5
            goto L27
        L1f:
            r4 = 8
            goto L27
        L22:
            r4 = 2
            goto L27
        L24:
            r4 = 3
            goto L27
        L26:
            r4 = 6
        L27:
            java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener> r3 = r3.listeners
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L2f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r3.next()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener r0 = (com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "reportingErrorCode: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = ", itemId: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.onLeaseErrorCondition(r4, r1)
            goto L2f
        L55:
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener
    public void onError(int r1, java.lang.String r2) {
            r0 = this;
            r0.notifyLeaseErrorCondition(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession.Listener
    public void onLeaseEnded(int r3) {
            r2 = this;
            java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener> r2 = r2.listeners
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L8:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1b
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener r3 = (com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener) r3
            r0 = 4
            java.lang.String r1 = ""
            r3.onLeaseErrorCondition(r0, r1)
            goto L8
        L1b:
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void refreshLeaseAutomatically(boolean r2) {
            r1 = this;
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r1 = r1.operations
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh
            r0.<init>(r2)
            r1.e(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void release() {
            r2 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.released
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            if (r0 == 0) goto La
            return
        La:
            Pj.h<com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation> r0 = r2.operations
            r1 = 0
            r0.H(r1)
            java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener> r0 = r2.listeners
            r0.clear()
            com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession r0 = r2.session
            r0.release()
            Nj.G r0 = r2.scope
            Nj.H.d(r0, r1)
            java.util.concurrent.ExecutorService r0 = r2.leaseExecutor
            r0.shutdown()
            java.util.concurrent.ExecutorService r2 = r2.forwardingLeaseExecutor
            r2.shutdown()
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void removeListener(com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager$Listener> r1 = r1.listeners
            r1.remove(r2)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public com.apple.android.music.playback.model.MediaAssetInfo requestAsset(long r11, java.lang.String r13, java.lang.String[] r14) throws com.apple.android.music.playback.model.ErrorConditionException, com.apple.android.music.playback.model.NetworkConnectionDeniedException {
            r10 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r10.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 == 0) goto L57
            boolean r5 = r10.shouldForceLeaseAcquisition()
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            kotlin.jvm.internal.l.c(r0, r1)
            com.apple.android.music.playback.player.kotlinlease.lease.IPlaybackLeaseSession r0 = r10.session
            long r7 = r0.getNextSequence()
            Nj.s r6 = new Nj.s
            r6.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r1 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset
            if (r14 == 0) goto L2e
            java.util.List r14 = p042bi.n.m0(r14)
        L2a:
            r2 = r11
            r9 = r13
            r4 = r14
            goto L31
        L2e:
            bi.x r14 = p042bi.x.f36258a
            goto L2a
        L31:
            r1.<init>(r2, r4, r5, r6, r7, r9)
            boolean r10 = r10.tryQueue(r1)
            r11 = 0
            if (r10 != 0) goto L3c
            goto L4a
        L3c:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1 r10 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestAsset$1     // Catch: java.lang.Exception -> L4a java.lang.InterruptedException -> L4b
            r10.<init>(r6, r11)     // Catch: java.lang.Exception -> L4a java.lang.InterruptedException -> L4b
            ei.f r12 = p108ei.f.f57341a     // Catch: java.lang.Exception -> L4a java.lang.InterruptedException -> L4b
            java.lang.Object r10 = Nj.C1699g.d(r12, r10)     // Catch: java.lang.Exception -> L4a java.lang.InterruptedException -> L4b
            com.apple.android.music.playback.model.MediaAssetInfo r10 = (com.apple.android.music.playback.model.MediaAssetInfo) r10     // Catch: java.lang.Exception -> L4a java.lang.InterruptedException -> L4b
            return r10
        L4a:
            return r11
        L4b:
            android.os.OperationCanceledException r10 = new android.os.OperationCanceledException
            java.lang.String r11 = "Asset request interrupted for item: "
            java.lang.String r11 = C3.J.b(r2, r11)
            r10.<init>(r11)
            throw r10
        L57:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r10 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r10.<init>()
            throw r10
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void requestLeaseAsync(java.lang.String r4, java.lang.Runnable r5) {
            r3 = this;
            java.util.concurrent.ExecutorService r0 = r3.forwardingLeaseExecutor
            java.util.Objects.toString(r0)
            java.util.concurrent.ExecutorService r0 = r3.forwardingLeaseExecutor
            J6.i r1 = new J6.i
            r2 = 1
            r1.<init>(r4, r3, r5, r2)
            r0.submit(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean requestLeaseAwait(java.lang.String r1) {
            r0 = this;
            boolean r0 = r0.requestLease(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void resetPlaybackInitiationMode() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<com.apple.android.music.playback.model.PlaybackInitiationMode> r1 = r1.playbackInitiationMode
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER
            r1.set(r0)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void setLeaseInProgress(boolean r1) {
            r0 = this;
            ai.o r0 = new ai.o
            java.lang.String r1 = "An operation is not implemented: Not Implemented"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void setPlaybackInitiationMode(com.apple.android.music.playback.model.PlaybackInitiationMode r2) {
            r1 = this;
            java.lang.String r0 = "playbackInitiationMode"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER
            if (r2 == r0) goto L1b
            java.util.concurrent.atomic.AtomicReference<com.apple.android.music.playback.model.PlaybackInitiationMode> r0 = r1.playbackInitiationMode
            r0.set(r2)
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_PLAY
            if (r2 != r0) goto L17
            r2 = 0
            r1.requestLeaseAsync(r2, r2)
            return
        L17:
            r2.toString()
            return
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Not allowed to set this value. You should only set user initiated values"
            r1.<init>(r2)
            throw r1
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public void setPlaybackInitiationMode(com.apple.android.music.playback.model.PlaybackInitiationMode r3, com.apple.android.music.playback.model.PlayerMediaItem r4) {
            r2 = this;
            java.lang.String r0 = "playbackInitiationMode"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto Lf
            boolean r0 = r4.isLiveRadio()
            r1 = 1
            if (r0 != r1) goto Lf
            goto L17
        Lf:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r2.playerContext
            boolean r0 = r0.shouldUseLeaseForSubscriptionPlayback()
            if (r0 != 0) goto L25
        L17:
            if (r4 == 0) goto L1c
            r4.isLiveRadio()
        L1c:
            com.apple.android.music.playback.player.MediaPlayerContext r2 = r2.playerContext
            r2.shouldUseLeaseForSubscriptionPlayback()
            r3.toString()
            return
        L25:
            r2.setPlaybackInitiationMode(r3)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager
    public boolean shouldForceLeaseAcquisition() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<com.apple.android.music.playback.model.PlaybackInitiationMode> r0 = r0.playbackInitiationMode
            java.lang.Object r0 = r0.get()
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = (com.apple.android.music.playback.model.PlaybackInitiationMode) r0
            boolean r0 = r0.isUserInitiated()
            return r0
    }
}
