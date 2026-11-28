package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiRepositoryHolder {
    public static final com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion Companion = null;
    public static volatile com.apple.android.music.mediaapi.repository.MediaApiRepository instance;
    private static volatile p380s9.c mediaApiSharedPreferences;
    private static B9.a mediaApiTokenProvider;
    private static p380s9.b resourceProvider;
    private static final Nj.AbstractC1704i0 singleThreadDispatcher = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0007¢\u0006\u0004\b%\u0010\u0003J\u0010\u0010&\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00105R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00106¨\u00067"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;", "", "<init>", "()V", "Ls9/a;", "errorReporter", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "buildMediaApiRepositoryImpl", "(Ls9/a;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "", "isInitialized", "()Z", "Ls9/c;", "mediaApiSharedPreferences", "Ls9/b;", "resourceProvider", "LB9/a;", "mediaApiTokenProvider", "", "init", "(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V", "getMediaApiSharedPreferences$SV_MediaApi_release", "()Ls9/c;", "getMediaApiSharedPreferences", "getMediaApiTokenProvider$SV_MediaApi_release", "()LB9/a;", "getMediaApiTokenProvider", "getMediaApiResourceProvider", "()Ls9/b;", "Lw9/a;", "getMediaApi", "()Lw9/a;", "getMediaApiWithHTTPCache", "LNj/G;", "scope", "clearAsync", "(LNj/G;)V", "clearBlocking", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "instance", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "getInstance", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "setInstance", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V", "LNj/i0;", "singleThreadDispatcher", "LNj/i0;", "getSingleThreadDispatcher", "()LNj/i0;", "Ls9/b;", "Ls9/c;", "LB9/a;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private final com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl buildMediaApiRepositoryImpl(p380s9.a r8) {
                r7 = this;
                w9.a r1 = r7.getMediaApi()
                java.lang.Class<com.apple.android.music.mediaapi.cache.MediaApiCache> r7 = com.apple.android.music.mediaapi.cache.MediaApiCache.class
                kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
                vi.d r7 = r0.b(r7)
                monitor-enter(r7)
                com.apple.android.music.mediaapi.cache.MediaApiCache r0 = p319p9.i.f68191a     // Catch: java.lang.Throwable -> L34
                if (r0 != 0) goto L37
                lb.a r0 = Oc.c.h()     // Catch: java.lang.Throwable -> L34
                Ck.b0 r0 = r0.a()     // Catch: java.lang.Throwable -> L34
                java.lang.Object r0 = r0.f2301a     // Catch: java.lang.Throwable -> L34
                android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L34
                java.lang.Class<com.apple.android.music.mediaapi.cache.MediaApiCache> r2 = com.apple.android.music.mediaapi.cache.MediaApiCache.class
                java.lang.String r3 = "MediaApiCache"
                androidx.room.w$a r0 = androidx.room.C2985t.a(r0, r2, r3)     // Catch: java.lang.Throwable -> L34
                r2 = 0
                r0.f33825p = r2     // Catch: java.lang.Throwable -> L34
                r2 = 1
                r0.f33826q = r2     // Catch: java.lang.Throwable -> L34
                androidx.room.w r0 = r0.b()     // Catch: java.lang.Throwable -> L34
                com.apple.android.music.mediaapi.cache.MediaApiCache r0 = (com.apple.android.music.mediaapi.cache.MediaApiCache) r0     // Catch: java.lang.Throwable -> L34
                p319p9.i.f68191a = r0     // Catch: java.lang.Throwable -> L34
                goto L37
            L34:
                r0 = move-exception
                r8 = r0
                goto L4f
            L37:
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L34
                monitor-exit(r7)
                com.apple.android.music.mediaapi.cache.MediaApiCache r2 = p319p9.i.f68191a
                if (r2 == 0) goto L48
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl
                r6 = 0
                r3 = 0
                r5 = 4
                r4 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
            L48:
                java.lang.String r7 = "INSTANCE"
                kotlin.jvm.internal.l.m(r7)
                r7 = 0
                throw r7
            L4f:
                monitor-exit(r7)
                throw r8
        }

        public final java.lang.Object clear(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r2 = this;
                Nj.i0 r2 = r2.getSingleThreadDispatcher()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clear$2 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clear$2
                r1 = 0
                r0.<init>(r1)
                java.lang.Object r2 = Nj.C1699g.f(r2, r0, r3)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L13
                return r2
            L13:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        public final void clearAsync(Nj.G r3) {
                r2 = this;
                java.lang.String r2 = "scope"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clearAsync$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clearAsync$1
                r0 = 0
                r2.<init>(r0)
                r1 = 3
                Nj.C1699g.c(r3, r0, r0, r2, r1)
                return
        }

        public final void clearBlocking() {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clearBlocking$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion$clearBlocking$1
                r0 = 0
                r1.<init>(r0)
                Nj.C1699g.e(r1)
                return
        }

        public final com.apple.android.music.mediaapi.repository.MediaApiRepository getInstance() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepository r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.instance
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "instance"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        public final p455w9.InterfaceC6589a getMediaApi() {
                r0 = this;
                w9.a r0 = E.a.h()
                return r0
        }

        public final p380s9.b getMediaApiResourceProvider() {
                r0 = this;
                s9.b r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$getResourceProvider$cp()
                return r0
        }

        public final p380s9.c getMediaApiSharedPreferences$SV_MediaApi_release() {
                r1 = this;
                s9.c r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$getMediaApiSharedPreferences$cp()
                if (r1 == 0) goto L7
                return r1
            L7:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "MediaApiRepositoryHolder has not been initialized with a valid MediaApiSharedPreferences"
                r1.<init>(r0)
                throw r1
        }

        public final B9.a getMediaApiTokenProvider$SV_MediaApi_release() {
                r0 = this;
                B9.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$getMediaApiTokenProvider$cp()
                return r0
        }

        public final p455w9.InterfaceC6589a getMediaApiWithHTTPCache() {
                r0 = this;
                w9.a r0 = E.a.i()
                return r0
        }

        public final Nj.AbstractC1704i0 getSingleThreadDispatcher() {
                r0 = this;
                Nj.i0 r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$getSingleThreadDispatcher$cp()
                return r0
        }

        public final void init(p380s9.c r2, p380s9.a r3, p380s9.b r4, B9.a r5) {
                r1 = this;
                java.lang.String r0 = "mediaApiSharedPreferences"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "errorReporter"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$setResourceProvider$cp(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$setMediaApiSharedPreferences$cp(r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$setMediaApiTokenProvider$cp(r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.buildMediaApiRepositoryImpl(r3)
                r1.setInstance(r2)
                return
        }

        public final boolean isInitialized() {
                r0 = this;
                s9.c r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.access$getMediaApiSharedPreferences$cp()
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        public final void setInstance(com.apple.android.music.mediaapi.repository.MediaApiRepository r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.instance = r1
                return
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r1 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Nj.j0 r1 = new Nj.j0
            r1.<init>(r0)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.singleThreadDispatcher = r1
            return
    }

    public MediaApiRepositoryHolder() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ p380s9.c access$getMediaApiSharedPreferences$cp() {
            s9.c r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.mediaApiSharedPreferences
            return r0
    }

    public static final /* synthetic */ B9.a access$getMediaApiTokenProvider$cp() {
            B9.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.mediaApiTokenProvider
            return r0
    }

    public static final /* synthetic */ p380s9.b access$getResourceProvider$cp() {
            s9.b r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.resourceProvider
            return r0
    }

    public static final /* synthetic */ Nj.AbstractC1704i0 access$getSingleThreadDispatcher$cp() {
            Nj.i0 r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.singleThreadDispatcher
            return r0
    }

    public static final /* synthetic */ void access$setMediaApiSharedPreferences$cp(p380s9.c r0) {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.mediaApiSharedPreferences = r0
            return
    }

    public static final /* synthetic */ void access$setMediaApiTokenProvider$cp(B9.a r0) {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.mediaApiTokenProvider = r0
            return
    }

    public static final /* synthetic */ void access$setResourceProvider$cp(p380s9.b r0) {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.resourceProvider = r0
            return
    }

    public static final void clearBlocking() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            r0.clearBlocking()
            return
    }

    public static final p455w9.InterfaceC6589a getMediaApiWithHTTPCache() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    public static final void init(p380s9.c r1, p380s9.a r2, p380s9.b r3, B9.a r4) {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            r0.init(r1, r2, r3, r4)
            return
    }
}
