package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0017\u0018\u0000 >2\u00020\u0001:\u0001?B9\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0084@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0019H\u0084@¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R$\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0016R\"\u0010+\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0013\u00106\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010=\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/apple/android/music/common/BaseViewModel;", "Landroidx/lifecycle/b0;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "startListeningCloudServiceEvents", "()V", "", "code", "", "payload", "setAndNotifyActivityAttributeChange", "(ILjava/lang/Object;)V", "", "canLoadContent", "()Z", "updateNetworkConnectionStatus", "reloadFromCloudServiceEvent", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "updateLibraryAttributesForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "queryLibraryAttributesFromSource", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "responseCollection", "fetchLibraryArtworksIfNeeded", "onCleared", "Lcom/apple/android/music/viewmodel/a;", "Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/viewmodel/c;", "value", "hasNetworkConnection", "Z", "getHasNetworkConnection", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCatalogSubmitted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setCatalogSubmitted", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "Lcom/apple/android/music/common/B;", "cloudServiceEventsListener", "Lcom/apple/android/music/common/B;", "", "getCurrentPlaybackId", "()Ljava/lang/String;", "currentPlaybackId", "", "getCurrentPlaybackPersistentId", "()J", "currentPlaybackPersistentId", "getCurrentPlaybackState", "()I", "currentPlaybackState", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.BaseViewModel.a Companion = null;
    public static final long MOTION_ARTWORK_TIMEOUT_MS = 5000;
    private static final java.lang.String TAG = "BaseViewModel";
    protected com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface;
    private com.apple.android.music.common.B cloudServiceEventsListener;
    private boolean hasNetworkConnection;
    private java.util.concurrent.atomic.AtomicBoolean isCatalogSubmitted;
    protected com.apple.android.music.library2.LibraryViewModel libraryViewModel;
    protected com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    protected com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel", f = "BaseViewModel.kt", l = {171, 249}, m = "fetchLibraryArtworksIfNeeded")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.BaseViewModel f40386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f40387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseViewModel f40389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f40390e;

        public b(com.apple.android.music.common.BaseViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.BaseViewModel.b> r2) {
                r0 = this;
                r0.f40389d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f40388c = r2
                int r2 = r1.f40390e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f40390e = r2
                com.apple.android.music.common.BaseViewModel r2 = r1.f40389d
                r0 = 0
                java.lang.Object r1 = r2.fetchLibraryArtworksIfNeeded(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel$fetchLibraryArtworksIfNeeded$2", f = "BaseViewModel.kt", l = {250}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f40392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f40393c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {
            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.String[] r1 = (java.lang.String[]) r1
                    java.lang.System.currentTimeMillis()
                    com.apple.android.music.common.BaseViewModel.access$getTAG$cp()
                    int r0 = r1.length
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(androidx.lifecycle.MutableLiveData<java.lang.String[]> r1, long r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.BaseViewModel.c> r4) {
                r0 = this;
                r0.f40392b = r1
                r0.f40393c = r2
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.BaseViewModel$c r4 = new com.apple.android.music.common.BaseViewModel$c
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r3.f40392b
                long r1 = r3.f40393c
                r4.<init>(r0, r1, r5)
                return r4
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.BaseViewModel$c r0 = (com.apple.android.music.common.BaseViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f40391a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L30
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r4 = r3.f40392b
                Qj.g r4 = androidx.lifecycle.C2916n.a(r4)
                Qj.I r4 = com.apple.android.music.library3.Q0.F(r4, r2)
                com.apple.android.music.common.BaseViewModel$c$a r1 = new com.apple.android.music.common.BaseViewModel$c$a
                r1.<init>()
                r3.f40391a = r2
                java.lang.Object r3 = r4.collect(r1, r3)
                if (r3 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel", f = "BaseViewModel.kt", l = {147}, m = "queryLibraryAttributesFromSource")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f40394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseViewModel f40396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f40397d;

        public d(com.apple.android.music.common.BaseViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.BaseViewModel.d> r2) {
                r0 = this;
                r0.f40396c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f40395b = r2
                int r2 = r1.f40397d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f40397d = r2
                com.apple.android.music.common.BaseViewModel r2 = r1.f40396c
                r0 = 0
                java.lang.Object r1 = r2.queryLibraryAttributesFromSource(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.mediaapi.models.internals.LibraryAttributes> f40398a;

        public e(kotlin.jvm.internal.F<com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r1) {
                r0 = this;
                r0.<init>()
                r0.f40398a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                com.apple.android.music.common.BaseViewModel.access$getTAG$cp()
                if (r2 == 0) goto L13
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r2.getData()
                if (r3 == 0) goto L13
                int r3 = r3.length
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r3)
            L13:
                r3 = 0
                if (r2 == 0) goto L29
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getData()
                if (r2 == 0) goto L29
                int r0 = r2.length
                if (r0 != 0) goto L20
                r2 = r3
            L20:
                if (r2 == 0) goto L29
                java.lang.Object r2 = p042bi.n.S(r2)
                r3 = r2
                com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            L29:
                if (r3 == 0) goto L46
                com.apple.android.music.common.BaseViewModel.access$getTAG$cp()
                r3.getTitle()
                r3.getId()
                r3.getPersistentId()
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r3.getLibraryAttributes()
                java.util.Objects.toString(r2)
                kotlin.jvm.internal.F<com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r1 = r1.f40398a
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r3.getLibraryAttributes()
                r1.f62969a = r2
            L46:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel$updateLibraryAttributesForItem$1", f = "BaseViewModel.kt", l = {118}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseViewModel f40400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f40401c;

        public f(com.apple.android.music.common.BaseViewModel r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.BaseViewModel.f> r3) {
                r0 = this;
                r0.f40400b = r1
                r0.f40401c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.BaseViewModel$f r2 = new com.apple.android.music.common.BaseViewModel$f
                com.apple.android.music.common.BaseViewModel r0 = r1.f40400b
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f40401c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.BaseViewModel$f r0 = (com.apple.android.music.common.BaseViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40399a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r4.f40401c
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L25
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                r4.f40399a = r3
                com.apple.android.music.common.BaseViewModel r5 = r4.f40400b
                java.lang.Object r5 = r5.queryLibraryAttributesFromSource(r2, r4)
                if (r5 != r0) goto L25
                return r0
            L25:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r5
                if (r5 == 0) goto L2e
                if (r2 == 0) goto L2e
                r2.setLibraryAttributes(r5)
            L2e:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.common.BaseViewModel$a r0 = new com.apple.android.music.common.BaseViewModel$a
            r0.<init>()
            com.apple.android.music.common.BaseViewModel.Companion = r0
            return
    }

    public BaseViewModel() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a r8) {
            r7 = this;
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a r8, com.apple.android.music.viewmodel.a r9) {
            r7 = this;
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a r8, com.apple.android.music.viewmodel.a r9, com.apple.android.music.library2.LibraryViewModel r10) {
            r7 = this;
            r5 = 8
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a r1, com.apple.android.music.viewmodel.a r2, com.apple.android.music.library2.LibraryViewModel r3, com.apple.android.music.viewmodel.c r4) {
            r0 = this;
            r0.<init>()
            r0.activityLevelAttributesReaderInterface = r1
            r0.playerLevelAttributesReaderInterface = r2
            r0.libraryViewModel = r3
            r0.notifyActivityOfChanges = r4
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r1.<init>(r2)
            r0.isCatalogSubmitted = r1
            boolean r1 = r0.canLoadContent()
            r0.hasNetworkConnection = r1
            com.apple.android.music.common.B r1 = new com.apple.android.music.common.B
            r1.<init>()
            r0.cloudServiceEventsListener = r1
            r0.startListeningCloudServiceEvents()
            return
    }

    public /* synthetic */ BaseViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.common.BaseViewModel r0, p452w6.c r1) {
            kotlin.Unit r0 = startListeningCloudServiceEvents$lambda$0(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.BaseViewModel.TAG
            return r0
    }

    private final void startListeningCloudServiceEvents() {
            r3 = this;
            com.apple.android.music.common.B r0 = r3.cloudServiceEventsListener
            Ck.H r1 = new Ck.H
            r2 = 3
            r1.<init>(r3, r2)
            r0.b(r1)
            return
    }

    private static final kotlin.Unit startListeningCloudServiceEvents$lambda$0(com.apple.android.music.common.BaseViewModel r4, p452w6.c r5) {
            if (r5 == 0) goto L5
            w6.c$a r0 = r5.f80338a
            goto L6
        L5:
            r0 = 0
        L6:
            w6.c$a r1 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r0 != r1) goto L1b
            boolean r0 = r5 instanceof p452w6.a
            if (r0 == 0) goto L1b
            w6.a r5 = (p452w6.a) r5
            long r0 = r5.f80335c
            long r2 = r5.f80334b
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L1b
            r4.reloadFromCloudServiceEvent()
        L1b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final boolean canLoadContent() {
            r2 = this;
            gc.d r2 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r2.getClass()
            boolean r2 = p144gc.d.f(r0)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = r0.getUseCellularData(r1)
            if (r2 == 0) goto L30
            if (r0 != 0) goto L2e
            gc.d r2 = p144gc.d.d()
            r2.getClass()
            boolean r2 = p144gc.d.g()
            if (r2 == 0) goto L30
        L2e:
            r2 = 1
            return r2
        L30:
            r2 = 0
            return r2
    }

    public final java.lang.Object fetchLibraryArtworksIfNeeded(com.apple.android.music.mediaapi.models.MediaEntity r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            r13 = this;
            boolean r0 = r15 instanceof com.apple.android.music.common.BaseViewModel.b
            if (r0 == 0) goto L13
            r0 = r15
            com.apple.android.music.common.BaseViewModel$b r0 = (com.apple.android.music.common.BaseViewModel.b) r0
            int r1 = r0.f40390e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40390e = r1
            goto L18
        L13:
            com.apple.android.music.common.BaseViewModel$b r0 = new com.apple.android.music.common.BaseViewModel$b
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f40388c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f40390e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L12e
            goto L12e
        L2b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L33:
            com.apple.android.music.mediaapi.models.MediaEntity r14 = r0.f40387b
            com.apple.android.music.common.BaseViewModel r13 = r0.f40386a
            p020ai.r.b(r15)
            goto L67
        L3b:
            p020ai.r.b(r15)
            boolean r15 = r14 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r15 != 0) goto L4c
            boolean r15 = r14 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r15 != 0) goto L4c
            java.util.Objects.toString(r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L4c:
            ja.u0 r15 = p202ja.C5143u0.f60961a
            r0.f40386a = r13
            r0.f40387b = r14
            r0.f40390e = r4
            r15.getClass()
            ja.E0 r15 = p202ja.C5143u0.j()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r4 = p202ja.C5143u0.f60966f
            java.lang.Object r15 = r15.e(r4, r2, r0)
            if (r15 != r1) goto L67
            goto L12d
        L67:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            u3.a r13 = androidx.lifecycle.c0.a(r13)
            boolean r13 = Nj.H.g(r13)
            if (r13 != 0) goto L7a
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L7a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r14.getLibraryAttributes()
            r2 = 0
            if (r13 == 0) goto L86
            java.util.Map r13 = r13.getAllArtworkTokens()
            goto L87
        L86:
            r13 = r2
        L87:
            if (r13 == 0) goto L13a
            boolean r4 = r13.isEmpty()
            if (r4 == 0) goto L91
            goto L13a
        L91:
            java.lang.Long r4 = r14.getPersistentId()
            r5 = 0
            if (r4 == 0) goto L9e
            long r7 = r4.longValue()
            goto L9f
        L9e:
            r7 = r5
        L9f:
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 != 0) goto La6
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        La6:
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            boolean r5 = r13.containsKey(r4)
            if (r5 == 0) goto Lb1
            if (r15 == 0) goto Lb1
            goto Lca
        Lb1:
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            boolean r5 = r13.containsKey(r4)
            if (r5 == 0) goto Lba
            goto Lca
        Lba:
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.MOTION
            boolean r5 = r13.containsKey(r4)
            if (r5 == 0) goto Lc5
            if (r15 == 0) goto Lc5
            goto Lca
        Lc5:
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r13.containsKey(r4)
        Lca:
            java.lang.Object r13 = r13.get(r4)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto L137
            int r15 = r13.length()
            if (r15 != 0) goto Ld9
            goto L137
        Ld9:
            java.lang.String r13 = com.apple.android.music.common.N.q(r7, r13, r4)
            if (r13 == 0) goto L131
            int r15 = r13.length()
            if (r15 != 0) goto Le6
            goto L131
        Le6:
            i7.j r15 = p179i7.j.INSTANCE
            java.lang.String r13 = r15.q(r13)
            if (r13 == 0) goto Lfb
            int r13 = r13.length()
            if (r13 != 0) goto Lf5
            goto Lfb
        Lf5:
            r14.getId()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lfb:
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            com.apple.android.music.model.CollectionItemView r8 = r14.toCollectionItemView(r2)     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            if (r8 != 0) goto L108
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            return r13
        L108:
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r9.<init>()     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r7 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r12 = 0
            r10 = 0
            r11 = 4
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            com.apple.android.music.common.N r13 = com.apple.android.music.common.N.INSTANCE     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r13.x(r7, r4)     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            com.apple.android.music.common.BaseViewModel$c r13 = new com.apple.android.music.common.BaseViewModel$c     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r13.<init>(r9, r5, r2)     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r0.f40386a = r2     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r0.f40387b = r2     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r0.f40390e = r3     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            r14 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r13 = Nj.S0.b(r14, r13, r0)     // Catch: java.lang.Throwable -> L12e java.lang.Throwable -> L12e java.lang.Throwable -> L12e
            if (r13 != r1) goto L12e
        L12d:
            return r1
        L12e:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L131:
            java.util.Objects.toString(r4)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L137:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L13a:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }

    public final java.lang.String getCurrentPlaybackId() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 41
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final long getCurrentPlaybackPersistentId() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto L15
            r0 = 39
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.Long r2 = (java.lang.Long) r2
            if (r2 == 0) goto L15
            long r0 = r2.longValue()
            return r0
        L15:
            r0 = -1
            return r0
    }

    public final int getCurrentPlaybackState() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.playerLevelAttributesReaderInterface
            if (r2 == 0) goto L15
            r0 = 40
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L15
            int r2 = r2.intValue()
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final boolean getHasNetworkConnection() {
            r0 = this;
            boolean r0 = r0.hasNetworkConnection
            return r0
    }

    public final java.util.concurrent.atomic.AtomicBoolean isCatalogSubmitted() {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isCatalogSubmitted
            return r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            com.apple.android.music.common.B r0 = r1.cloudServiceEventsListener
            r0.a()
            r0 = 0
            r1.activityLevelAttributesReaderInterface = r0
            r1.playerLevelAttributesReaderInterface = r0
            r1.libraryViewModel = r0
            r1.notifyActivityOfChanges = r0
            return
    }

    public final java.lang.Object queryLibraryAttributesFromSource(com.apple.android.music.mediaapi.models.MediaEntity r5, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.common.BaseViewModel.d
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.common.BaseViewModel$d r0 = (com.apple.android.music.common.BaseViewModel.d) r0
            int r1 = r0.f40397d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40397d = r1
            goto L18
        L13:
            com.apple.android.music.common.BaseViewModel$d r0 = new com.apple.android.music.common.BaseViewModel$d
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f40395b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f40397d
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.jvm.internal.F r5 = r0.f40394a
            p020ai.r.b(r4)
            goto Lb2
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r4)
            r4 = 0
            if (r5 == 0) goto Lb4
            java.lang.String r1 = r5.getId()
            if (r1 != 0) goto L40
            goto Lb4
        L40:
            int r5 = r5.getContentType()
            r3 = 3
            if (r5 == r3) goto L55
            r3 = 4
            if (r5 == r3) goto L4f
            r3 = 5
            if (r5 == r3) goto L55
            r5 = r4
            goto L5a
        L4f:
            com.apple.android.music.mediaapi.models.Playlist r5 = new com.apple.android.music.mediaapi.models.Playlist
            r5.<init>(r1)
            goto L5a
        L55:
            com.apple.android.music.mediaapi.models.Album r5 = new com.apple.android.music.mediaapi.models.Album
            r5.<init>(r1)
        L5a:
            if (r5 != 0) goto L5d
            goto Lb4
        L5d:
            r5.getId()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r4.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r4.forEntity(r5)
            N6.f$a r5 = new N6.f$a
            r5.<init>()
            N6.f r1 = new N6.f
            r1.<init>(r5)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r4.withMediaLibraryQueryParams(r1)
            java.lang.Integer r5 = new java.lang.Integer
            r1 = 2
            r5.<init>(r1)
            java.lang.Integer[] r5 = new java.lang.Integer[]{r5}
            java.util.LinkedHashSet r5 = p042bi.L.q(r5)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r4.withSources(r5)
            r5 = 0
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r4.withQueryResults(r5)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r5 = r5.getInstance()
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4 = r4.build()
            Qj.g r4 = r5.queryEntityWithFlow(r4)
            com.apple.android.music.common.BaseViewModel$e r5 = new com.apple.android.music.common.BaseViewModel$e
            r5.<init>(r1)
            r0.f40394a = r1
            r0.f40397d = r2
            java.lang.Object r4 = r4.collect(r5, r0)
            if (r4 != r6) goto Lb1
            return r6
        Lb1:
            r5 = r1
        Lb2:
            T r4 = r5.f62969a
        Lb4:
            return r4
    }

    public void reloadFromCloudServiceEvent() {
            r0 = this;
            return
    }

    public final void setAndNotifyActivityAttributeChange(int r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.viewmodel.c r0 = r0.notifyActivityOfChanges
            if (r0 == 0) goto L7
            r0.setAndNotifyAttributeChange(r1, r2)
        L7:
            return
    }

    public final void setCatalogSubmitted(java.util.concurrent.atomic.AtomicBoolean r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.isCatalogSubmitted = r2
            return
    }

    public final void updateLibraryAttributesForItem(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            if (r4 == 0) goto L5
            r4.getTitle()
        L5:
            if (r4 == 0) goto La
            r4.getId()
        La:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto L15
            return
        L15:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.common.BaseViewModel$f r1 = new com.apple.android.music.common.BaseViewModel$f
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void updateNetworkConnectionStatus() {
            r1 = this;
            boolean r0 = r1.canLoadContent()
            r1.hasNetworkConnection = r0
            return
    }
}
