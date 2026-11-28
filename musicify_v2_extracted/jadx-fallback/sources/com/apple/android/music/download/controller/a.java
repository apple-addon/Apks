package com.apple.android.music.download.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.download.controller.a f43025a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f43026b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile com.apple.android.music.download.controller.DownloadService.d f43027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentLinkedQueue f43028d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentLinkedQueue f43029e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentLinkedQueue f43030f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.apple.android.music.download.controller.a.ServiceConnectionC0514a f43031g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f43032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f43033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object f43034j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Uj.C2505d f43035k = null;

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ServiceConnectionC0514a implements android.content.ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
                r3 = this;
                java.lang.String r3 = "name"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "service"
                kotlin.jvm.internal.l.g(r5, r3)
                boolean r3 = r5 instanceof com.apple.android.music.download.controller.DownloadService.d
                if (r3 == 0) goto L11
                com.apple.android.music.download.controller.DownloadService$d r5 = (com.apple.android.music.download.controller.DownloadService.d) r5
                goto L12
            L11:
                r5 = 0
            L12:
                r3 = 0
                if (r5 != 0) goto L21
                java.lang.Object r4 = com.apple.android.music.download.controller.a.f43034j
                monitor-enter(r4)
                com.apple.android.music.download.controller.a.f43032h = r3     // Catch: java.lang.Throwable -> L1e
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1e
                monitor-exit(r4)
                return
            L1e:
                r3 = move-exception
                monitor-exit(r4)
                throw r3
            L21:
                java.lang.Object r4 = com.apple.android.music.download.controller.a.f43034j
                monitor-enter(r4)
                com.apple.android.music.download.controller.a.f43027c = r5     // Catch: java.lang.Throwable -> L46
                r5.e()     // Catch: java.lang.Throwable -> L46
                com.apple.android.music.download.controller.a.f43032h = r3     // Catch: java.lang.Throwable -> L46
                java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43030f     // Catch: java.lang.Throwable -> L46
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L46
                java.lang.String r0 = "iterator(...)"
                kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.Throwable -> L46
            L36:
                boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L46
                if (r0 == 0) goto L49
                java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L46
                t8.c r0 = (p398t8.c) r0     // Catch: java.lang.Throwable -> L46
                r5.d(r0)     // Catch: java.lang.Throwable -> L46
                goto L36
            L46:
                r3 = move-exception
                goto Lcc
            L49:
                java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43030f     // Catch: java.lang.Throwable -> L46
                r3.clear()     // Catch: java.lang.Throwable -> L46
                t8.e$a r3 = p398t8.e.f76164b     // Catch: java.lang.Throwable -> L46
                t8.e r3 = r3.a()     // Catch: java.lang.Throwable -> L46
                r5.d(r3)     // Catch: java.lang.Throwable -> L46
                java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43028d     // Catch: java.lang.Throwable -> L46
                boolean r0 = r3.isEmpty()     // Catch: java.lang.Throwable -> L46
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L46
            L61:
                boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L46
                if (r1 == 0) goto L73
                java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L46
                com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1     // Catch: java.lang.Throwable -> L46
                boolean r2 = com.apple.android.music.download.controller.a.f43033i     // Catch: java.lang.Throwable -> L46
                r5.a(r1, r2)     // Catch: java.lang.Throwable -> L46
                goto L61
            L73:
                java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43028d     // Catch: java.lang.Throwable -> L46
                r3.clear()     // Catch: java.lang.Throwable -> L46
                java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43029e     // Catch: java.lang.Throwable -> L46
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L46
            L7e:
                boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L46
                if (r1 == 0) goto L8e
                java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L46
                B8.b r1 = (B8.b) r1     // Catch: java.lang.Throwable -> L46
                r5.c(r1)     // Catch: java.lang.Throwable -> L46
                goto L7e
            L8e:
                java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43029e     // Catch: java.lang.Throwable -> L46
                r3.clear()     // Catch: java.lang.Throwable -> L46
                ja.J r3 = p202ja.J.f60481a     // Catch: java.lang.Throwable -> L46
                r3.getClass()     // Catch: java.lang.Throwable -> L46
                ja.E0 r3 = p202ja.J.g()     // Catch: java.lang.Throwable -> L46
                java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L46
                O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60490j     // Catch: java.lang.Throwable -> L46
                r3.h(r2, r1)     // Catch: java.lang.Throwable -> L46
                if (r0 == 0) goto Lac
                boolean r3 = com.apple.android.music.download.controller.a.k()     // Catch: java.lang.Throwable -> L46
                r5.b(r3)     // Catch: java.lang.Throwable -> L46
            Lac:
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L46
                monitor-exit(r4)
                com.apple.android.music.utils.s$b r3 = com.apple.android.music.utils.C4172s.f51405c
                com.apple.android.music.utils.s r4 = r3.a()
                com.apple.android.music.utils.s$c r4 = r4.f51410b
                java.util.Objects.toString(r4)
                com.apple.android.music.utils.s r4 = r3.a()
                com.apple.android.music.utils.s$c r4 = r4.f51410b
                com.apple.android.music.utils.s$c r0 = com.apple.android.music.utils.C4172s.c.WAITING_TO_DOWNLOAD
                if (r4 != r0) goto Lcb
                com.apple.android.music.utils.s r3 = r3.a()
                r5.d(r3)
            Lcb:
                return
            Lcc:
                monitor-exit(r4)
                throw r3
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName r1) {
                r0 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = com.apple.android.music.download.controller.a.f43034j
                monitor-enter(r0)
                r1 = 0
                com.apple.android.music.download.controller.a.f43027c = r1     // Catch: java.lang.Throwable -> L12
                r1 = 0
                com.apple.android.music.download.controller.a.f43032h = r1     // Catch: java.lang.Throwable -> L12
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12
                monitor-exit(r0)
                return
            L12:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43036a = null;

        static {
                B8.a$a[] r0 = B8.a.EnumC0014a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                B8.a$a r1 = B8.a.EnumC0014a.ERROR_LOW_SPACE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                B8.a$a r1 = B8.a.EnumC0014a.SERVER_SLOT_UNAVAILABLE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                B8.a$a r1 = B8.a.EnumC0014a.SERVER_ERROR_ITEMS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                B8.a$a r1 = B8.a.EnumC0014a.SERVER_CONSTRAINT_ERROR     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                B8.a$a r1 = B8.a.EnumC0014a.ERROR_EXPLICIT_ITEM_DETECTED     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.download.controller.a.b.f43036a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.controller.DownloadHelper$download$4", f = "DownloadHelper.kt", l = {310}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.BaseContentItem f43038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f43039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p379s8.c f43040d;

        public c(com.apple.android.music.model.BaseContentItem r1, android.content.Context r2, p379s8.c r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f43038b = r1
                r0.f43039c = r2
                r0.f43040d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.download.controller.a$c r3 = new com.apple.android.music.download.controller.a$c
                s8.c r0 = r2.f43040d
                com.apple.android.music.model.BaseContentItem r1 = r2.f43038b
                android.content.Context r2 = r2.f43039c
                r3.<init>(r1, r2, r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.download.controller.a$c r0 = (com.apple.android.music.download.controller.a.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f43037a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f43037a = r2
                com.apple.android.music.model.BaseContentItem r4 = r3.f43038b
                android.content.Context r1 = r3.f43039c
                java.lang.Object r4 = com.apple.android.music.utils.C4153i.b(r4, r1, r2, r2, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L33
                s8.c r3 = r3.f43040d
                r3.invoke()
                goto L3e
            L33:
                java.lang.String r3 = com.apple.android.music.download.controller.a.f43026b
                java.lang.String r4 = "Not allowed, content ratings"
                int r3 = android.util.Log.d(r3, r4)
                Nj.K.c(r3)
            L3e:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.download.controller.a r0 = new com.apple.android.music.download.controller.a
            r0.<init>()
            com.apple.android.music.download.controller.a.f43025a = r0
            java.lang.Class<com.apple.android.music.download.controller.a> r0 = com.apple.android.music.download.controller.a.class
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.download.controller.a.f43026b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.apple.android.music.download.controller.a.f43034j = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.download.controller.a.f43035k = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            androidx.work.impl.utils.h r1 = new androidx.work.impl.utils.h
            M5.s r1 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            M5.s r4 = M5.s.UNMETERED
            java.lang.String r2 = "networkType"
            kotlin.jvm.internal.l.g(r4, r2)
            androidx.work.impl.utils.h r3 = new androidx.work.impl.utils.h
            r14 = 0
            r3.<init>(r14)
            java.util.Set r13 = p042bi.v.R0(r1)
            M5.e r2 = new M5.e
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 1
            r9 = -1
            r11 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.HOURS
            M5.B$a r3 = new M5.B$a
            java.lang.Class<com.apple.android.music.download.v3.artwork.ArtworkRepairWorker> r5 = com.apple.android.music.download.v3.artwork.ArtworkRepairWorker.class
            r6 = 24
            r3.<init>(r5, r6, r1)
            U5.z r1 = r3.f12244b
            r1.f22178j = r2
            java.util.Set<java.lang.String> r1 = r3.f12245c
            java.lang.String r2 = "ArtworkRepairWorker"
            r1.add(r2)
            M5.E r1 = r3.a()
            M5.B r1 = (M5.B) r1
            N5.Z r0 = N5.Z.f(r0)
            java.lang.String r3 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            M5.i r5 = M5.EnumC1649i.KEEP
            r0.d(r2, r5, r1)
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            N5.Z r0 = N5.Z.f(r0)
            kotlin.jvm.internal.l.f(r0, r3)
            androidx.work.impl.utils.h r0 = new androidx.work.impl.utils.h
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            androidx.work.impl.utils.h r3 = new androidx.work.impl.utils.h
            r3.<init>(r14)
            java.util.Set r13 = p042bi.v.R0(r0)
            M5.e r2 = new M5.e
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            r9 = -1
            r11 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13)
            int r0 = com.apple.android.music.download.v3.lyrics.OfflineLyricsBackFillWorker.f43059a
            java.util.concurrent.ConcurrentLinkedQueue r0 = new java.util.concurrent.ConcurrentLinkedQueue
            r0.<init>()
            com.apple.android.music.download.controller.a.f43028d = r0
            java.util.concurrent.ConcurrentLinkedQueue r0 = new java.util.concurrent.ConcurrentLinkedQueue
            r0.<init>()
            com.apple.android.music.download.controller.a.f43029e = r0
            java.util.concurrent.ConcurrentLinkedQueue r0 = new java.util.concurrent.ConcurrentLinkedQueue
            r0.<init>()
            com.apple.android.music.download.controller.a.f43030f = r0
            com.apple.android.music.download.controller.a$a r0 = new com.apple.android.music.download.controller.a$a
            r0.<init>()
            com.apple.android.music.download.controller.a.f43031g = r0
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void a() {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L13
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L13
            int r1 = com.apple.android.music.download.controller.DownloadService.f43003M
            r0.b()
        L13:
            return
    }

    public static final void b(com.apple.android.music.model.BaseContentItem r3) {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L41
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L41
            E8.e r0 = r0.f43008c
            r0.getClass()
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r3, r1)
            G8.x r0 = r0.f3273f
            r0.w(r3)
            D8.f r0 = D8.f.f2775a
            java.lang.String r3 = r3.getId()
            java.lang.String r1 = "getId(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r0 = D8.f.f2778d
            java.lang.Object r1 = r0.get(r3)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto L39
            r2 = 0
            r1.a(r2)
        L39:
            r0.remove(r3)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, D8.b> r0 = D8.f.f2777c
            r0.remove(r3)
        L41:
            return
    }

    public static final void c(android.content.Context r6, com.apple.android.music.model.BaseContentItem r7, boolean r8, boolean r9, boolean r10) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "downloadItem"
            kotlin.jvm.internal.l.g(r7, r0)
            r7.getId()
            r7.getTitle()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L1ab
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L1ab
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L37
            lh.b r6 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r8 = new com.apple.android.music.common.event.UpsellEvent
            r8.<init>(r7)
            r6.f(r8)
            return
        L37:
            com.apple.android.music.settings.services.MediaTransferService$b r0 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r2 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            r3 = 0
            if (r0 != r2) goto L82
            boolean r7 = r6 instanceof android.app.Activity
            if (r7 == 0) goto L1ab
            boolean r7 = r6 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r7 == 0) goto L49
            r3 = r6
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
        L49:
            if (r3 == 0) goto L1ab
            com.apple.android.music.commerce.fragments.b$c r7 = new com.apple.android.music.commerce.fragments.b$c
            r7.<init>()
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
            android.content.res.Resources r8 = r6.getResources()
            r9 = 2132018945(0x7f140701, float:1.967621E38)
            java.lang.String r8 = r8.getString(r9)
            r7.f40223a = r8
            com.apple.android.music.download.g r8 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r9 = com.apple.android.music.download.g.SDCARD
            if (r8 != r9) goto L71
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2132018943(0x7f1406ff, float:1.9676207E38)
            java.lang.String r6 = r6.getString(r8)
            goto L7c
        L71:
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2132018941(0x7f1406fd, float:1.9676203E38)
            java.lang.String r6 = r6.getString(r8)
        L7c:
            r7.f40224b = r6
            r3.l0(r7)
            return
        L82:
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.g()
            r2 = 0
            if (r0 == 0) goto L97
            r0 = r2
            goto Lae
        L97:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r5 = p202ja.C5143u0.f60974o
            java.lang.Object r0 = r0.d(r5, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        Lae:
            if (r0 == 0) goto Lff
            if (r8 != 0) goto Lff
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            android.content.res.Resources r9 = r6.getResources()
            com.apple.android.music.commerce.fragments.b$d r10 = new com.apple.android.music.commerce.fragments.b$d
            r0 = 2132018274(0x7f140462, float:1.967485E38)
            java.lang.String r0 = r9.getString(r0)
            o7.l r1 = new o7.l
            r2 = 1
            r1.<init>(r6, r2, r7)
            r10.<init>(r0, r1)
            r8.add(r10)
            com.apple.android.music.commerce.fragments.b$d r10 = new com.apple.android.music.commerce.fragments.b$d
            r0 = 2132018273(0x7f140461, float:1.9674848E38)
            java.lang.String r0 = r9.getString(r0)
            o7.m r1 = new o7.m
            r1.<init>(r6, r2, r7)
            r10.<init>(r0, r1)
            r8.add(r10)
            boolean r7 = r6 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r7 == 0) goto Leb
            r3 = r6
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
        Leb:
            if (r3 == 0) goto L1ab
            r6 = 2132018275(0x7f140463, float:1.9674852E38)
            java.lang.String r6 = r9.getString(r6)
            r7 = 2132018272(0x7f140460, float:1.9674846E38)
            java.lang.String r7 = r9.getString(r7)
            r3.n0(r6, r8, r7)
            return
        Lff:
            if (r9 == 0) goto L104
            if (r10 == 0) goto L104
            r2 = r1
        L104:
            gc.d r8 = p144gc.d.d()
            r8.getClass()
            boolean r8 = p144gc.d.f(r6)
            if (r8 == 0) goto L19b
            boolean r8 = p202ja.J.d()
            if (r8 != 0) goto L175
            gc.d r8 = p144gc.d.d()
            r8.getClass()
            boolean r8 = p144gc.d.e(r6)
            if (r8 == 0) goto L175
            boolean r7 = r6 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r7 == 0) goto L1ab
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            r9 = r6
            com.apple.android.music.common.activity.BaseActivity r9 = (com.apple.android.music.common.activity.BaseActivity) r9
            android.content.res.Resources r10 = r9.getResources()
            r0 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r10 = r10.getString(r0)
            r8.<init>(r10, r3)
            r7.add(r8)
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            android.content.res.Resources r10 = r9.getResources()
            r0 = 2132018046(0x7f14037e, float:1.9674388E38)
            java.lang.String r10 = r10.getString(r0)
            s8.b r0 = new s8.b
            r0.<init>(r6)
            r8.<init>(r10, r0)
            r7.add(r8)
            android.content.res.Resources r6 = r9.getResources()
            r8 = 2132018052(0x7f140384, float:1.96744E38)
            java.lang.String r6 = r6.getString(r8)
            android.content.res.Resources r8 = r9.getResources()
            r10 = 2132018051(0x7f140383, float:1.9674398E38)
            java.lang.String r8 = r8.getString(r10)
            r9.n0(r6, r7, r8)
            return
        L175:
            s8.c r8 = new s8.c
            r8.<init>(r7, r6, r9, r10)
            int r9 = r7.getContentType()
            r10 = 30
            if (r9 == r10) goto L18f
            int r9 = r7.getContentType()
            r10 = 27
            if (r9 != r10) goto L18b
            goto L18f
        L18b:
            r8.invoke()
            return
        L18f:
            com.apple.android.music.download.controller.a$c r9 = new com.apple.android.music.download.controller.a$c
            r9.<init>(r7, r6, r8, r3)
            r6 = 3
            Uj.d r7 = com.apple.android.music.download.controller.a.f43035k
            Nj.C1699g.c(r7, r3, r3, r9, r6)
            return
        L19b:
            if (r2 == 0) goto L1a1
            e(r7, r1)
            return
        L1a1:
            gc.d r7 = p144gc.d.d()
            r7.getClass()
            p144gc.d.i(r6)
        L1ab:
            return
    }

    public static /* synthetic */ void d(android.content.Context r4, com.apple.android.music.model.BaseContentItem r5, boolean r6, int r7) {
            r0 = r7 & 4
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r3 = r7 & 8
            if (r3 == 0) goto Le
            r1 = r2
        Le:
            r7 = r7 & 16
            if (r7 == 0) goto L13
            r6 = r2
        L13:
            c(r4, r5, r0, r1, r6)
            return
    }

    public static void e(com.apple.android.music.model.BaseContentItem r2, boolean r3) {
            r2.getId()
            r2.getTitle()
            java.lang.Object r0 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r0)
            com.apple.android.music.download.controller.DownloadService$d r1 = com.apple.android.music.download.controller.a.f43027c     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            com.apple.android.music.download.controller.a.f43033i = r3     // Catch: java.lang.Throwable -> L18
            java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43028d     // Catch: java.lang.Throwable -> L18
            r3.add(r2)     // Catch: java.lang.Throwable -> L18
            s()     // Catch: java.lang.Throwable -> L18
            goto L1d
        L18:
            r2 = move-exception
            goto L21
        L1a:
            r1.a(r2, r3)     // Catch: java.lang.Throwable -> L18
        L1d:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            return
        L21:
            monitor-exit(r0)
            throw r2
    }

    public static final p398t8.d f() {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            r1 = 0
            if (r0 == 0) goto L14
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L14
            s8.g r0 = r0.f43006a
            t8.d r0 = r0.f75483k
            return r0
        L14:
            return r1
    }

    public static final float g(java.lang.String r2) {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L27
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L25
            s8.g r0 = r0.f43006a
            F.a r1 = r0.f75482j
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L25
            F.a r0 = r0.f75482j
            java.lang.Object r2 = r0.get(r2)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            return r2
        L25:
            r2 = 0
            return r2
        L27:
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r2
    }

    public static int h(int r1) {
            r0 = 3
            if (r1 == r0) goto L18
            r0 = 4
            if (r1 == r0) goto L14
            r0 = 8
            if (r1 == r0) goto L14
            r0 = 9
            if (r1 == r0) goto L10
            r1 = 0
            return r1
        L10:
            r1 = 2131231939(0x7f0804c3, float:1.8079973E38)
            return r1
        L14:
            r1 = 2131231940(0x7f0804c4, float:1.8079975E38)
            return r1
        L18:
            r1 = 2131231936(0x7f0804c0, float:1.8079967E38)
            return r1
    }

    public static int i(com.apple.android.music.mediaapi.models.MediaEntity r10) {
            r0 = 0
            if (r10 != 0) goto L5
            goto Lb1
        L5:
            boolean r1 = r10 instanceof com.apple.android.music.mediaapi.models.Song
            if (r1 != 0) goto L17
            boolean r1 = r10 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r1 != 0) goto L17
            boolean r1 = r10 instanceof com.apple.android.music.mediaapi.models.Movie
            if (r1 != 0) goto L17
            boolean r1 = r10 instanceof com.apple.android.music.mediaapi.models.TvEpisode
            if (r1 != 0) goto L17
            goto Lb1
        L17:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r10.getLibraryAttributes()
            if (r1 == 0) goto L22
            int r2 = r1.getActionButtonState()
            goto L23
        L22:
            r2 = r0
        L23:
            r10.getTitle()
            r10.getId()
            r10.getPersistentId()
            java.lang.Long r3 = r10.getPersistentId()
            r4 = 0
            if (r3 == 0) goto L39
            long r6 = r3.longValue()
            goto L3a
        L39:
            r6 = r4
        L3a:
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r4 = 8
            if (r3 <= 0) goto L96
            t8.e$a r3 = p398t8.e.f76164b
            t8.e r5 = r3.a()
            java.lang.String r8 = java.lang.String.valueOf(r6)
            boolean r5 = r5.b(r8)
            if (r5 == 0) goto L57
            boolean r10 = m()
            if (r10 == 0) goto L79
            goto L93
        L57:
            t8.e r5 = r3.a()
            java.lang.String r8 = java.lang.String.valueOf(r6)
            java.lang.String r9 = "id"
            kotlin.jvm.internal.l.g(r8, r9)
            java.util.HashMap<java.lang.String, t8.d> r5 = r5.f76166a
            java.lang.Object r5 = r5.get(r8)
            t8.d r5 = (p398t8.d) r5
            if (r5 == 0) goto L7a
            t8.d r8 = p398t8.d.REQUEST_RECEIVED
            if (r5 != r8) goto L7a
            boolean r10 = m()
            if (r10 == 0) goto L79
            goto L93
        L79:
            return r4
        L7a:
            t8.e r3 = r3.a()
            java.lang.String r5 = java.lang.String.valueOf(r6)
            kotlin.jvm.internal.l.g(r5, r9)
            java.util.HashMap<java.lang.String, t8.d> r3 = r3.f76166a
            java.lang.Object r3 = r3.get(r5)
            t8.d r3 = (p398t8.d) r3
            if (r3 == 0) goto L96
            t8.d r5 = p398t8.d.START
            if (r3 != r5) goto L96
        L93:
            r10 = 9
            return r10
        L96:
            boolean r10 = r10.isAvailable()
            if (r10 != 0) goto L9f
            r10 = 10
            return r10
        L9f:
            r10 = 2
            if (r2 == r10) goto Lb2
            r10 = 4
            if (r2 == r10) goto Lb2
            if (r2 == r4) goto Lb2
            if (r1 == 0) goto Lb1
            boolean r10 = r1.isDownloaded()
            if (r10 == 0) goto Lb1
            r10 = 3
            return r10
        Lb1:
            return r0
        Lb2:
            return r2
    }

    public static boolean j(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r3.getLibraryAttributes()
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r0 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            goto L11
        L10:
            r3 = 0
        L11:
            if (r3 != 0) goto L14
            goto L35
        L14:
            int r0 = r3.getLibraryItemCount()
            int r1 = r3.getDownloadedItemCount()
            int r3 = r3.getAvailableItemCount()
            r2 = 1
            if (r4 != r2) goto L2e
            if (r0 <= 0) goto L35
            if (r1 <= 0) goto L35
            if (r3 <= 0) goto L35
            if (r0 <= r1) goto L34
            if (r3 > r1) goto L35
            goto L34
        L2e:
            if (r1 <= 0) goto L35
            if (r3 <= 0) goto L35
            if (r3 > r1) goto L35
        L34:
            return r2
        L35:
            r3 = 0
            return r3
    }

    public static final boolean k() {
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.g()
            if (r0 != 0) goto L2b
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = r0.getUseCellularData(r1)
            if (r0 == 0) goto L29
            boolean r0 = p202ja.J.d()
            if (r0 == 0) goto L29
            goto L2b
        L29:
            r0 = 0
            return r0
        L2b:
            r0 = 1
            return r0
    }

    public static final boolean l() {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L1b
            E8.e r0 = r0.f43008c
            s8.g r0 = r0.f3269b
            int r0 = r0.b()
            if (r0 <= 0) goto L1b
            r0 = 1
            return r0
        L1b:
            return r1
    }

    public static final boolean m() {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L1a
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L1a
            E8.e r0 = r0.f43008c
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f3279y
            boolean r0 = r0.get()
            if (r0 == 0) goto L1a
            r0 = 1
            return r0
        L1a:
            r0 = 0
            return r0
    }

    public static final boolean n(com.apple.android.music.model.BaseContentItem r2) {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L24
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L24
            E8.e r0 = r0.f43008c
            r0.getClass()
            java.lang.String r1 = "contentItem"
            kotlin.jvm.internal.l.g(r2, r1)
            G8.x r0 = r0.f3273f
            G8.A r2 = r0.c(r2)
            G8.A r0 = G8.A.DOWNLOADING
            if (r2 != r0) goto L24
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    public static boolean o(com.apple.android.music.mediaapi.models.Playlist r1) {
            if (r1 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L10
            boolean r1 = r1.isDownloaded()
            r0 = 1
            if (r1 != r0) goto L10
            return r0
        L10:
            r1 = 0
            return r1
    }

    public static final void p() {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L14
            E8.e r0 = r0.f43008c
            r0.h()
        L14:
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = p202ja.J.g()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60488h
            r0.h(r2, r1)
            return
    }

    public static final void q(p398t8.c r3) {
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r0)
            com.apple.android.music.download.controller.DownloadService$d r1 = com.apple.android.music.download.controller.a.f43027c     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L15
            r3.toString()     // Catch: java.lang.Throwable -> L13
            r1.d(r3)     // Catch: java.lang.Throwable -> L13
            goto L21
        L13:
            r3 = move-exception
            goto L25
        L15:
            java.util.concurrent.ConcurrentLinkedQueue r1 = com.apple.android.music.download.controller.a.f43030f     // Catch: java.lang.Throwable -> L13
            r1.size()     // Catch: java.lang.Throwable -> L13
            boolean r2 = com.apple.android.music.download.controller.a.f43032h     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L21
            r1.add(r3)     // Catch: java.lang.Throwable -> L13
        L21:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)
            return
        L25:
            monitor-exit(r0)
            throw r3
    }

    public static final void r() {
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L15
            E8.e r0 = r0.f43008c
            r1 = 0
            r0.g(r1)
        L15:
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = p202ja.J.g()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60488h
            r0.h(r2, r1)
            return
    }

    public static final void s() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.Object r1 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r1)
            boolean r2 = com.apple.android.music.download.controller.a.f43032h     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto Lf
            monitor-exit(r1)
            return
        Lf:
            com.apple.android.music.download.controller.DownloadService$d r2 = com.apple.android.music.download.controller.a.f43027c     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L15
            monitor-exit(r1)
            return
        L15:
            r2 = 1
            com.apple.android.music.download.controller.a.f43032h = r2     // Catch: java.lang.Throwable -> L3c
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.apple.android.music.download.controller.DownloadService> r2 = com.apple.android.music.download.controller.DownloadService.class
            r1.<init>(r0, r2)
            r0.startForegroundService(r1)     // Catch: java.lang.Exception -> L2f
            com.apple.android.music.download.controller.a$a r2 = com.apple.android.music.download.controller.a.f43031g     // Catch: java.lang.Exception -> L2f
            if (r2 == 0) goto L38
            r3 = 16
            r0.bindService(r1, r2, r3)     // Catch: java.lang.Exception -> L2f
            return
        L2f:
            java.lang.Object r0 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r0)
            r1 = 0
            com.apple.android.music.download.controller.a.f43032h = r1     // Catch: java.lang.Throwable -> L39
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L39
            monitor-exit(r0)
        L38:
            return
        L39:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L3c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public static final void t() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.download.controller.a$a r1 = com.apple.android.music.download.controller.a.f43031g
            if (r1 != 0) goto Lb
            goto L4c
        Lb:
            r2 = 0
            r3 = 0
            r0.unbindService(r1)     // Catch: java.lang.Throwable -> L33 java.lang.IllegalArgumentException -> L42
            gc.d r1 = p144gc.d.d()     // Catch: java.lang.Throwable -> L33 java.lang.IllegalArgumentException -> L42
            gc.e r1 = r1.f58710a     // Catch: java.lang.Throwable -> L33 java.lang.IllegalArgumentException -> L42
            if (r1 == 0) goto L25
            boolean r4 = r1.f58719a     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L33
            if (r4 == 0) goto L25
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L33
            r0.unregisterReceiver(r1)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L33
            r1.f58719a = r2     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L33
        L25:
            java.lang.Object r0 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r0)
            com.apple.android.music.download.controller.a.f43027c = r3     // Catch: java.lang.Throwable -> L30
            com.apple.android.music.download.controller.a.f43032h = r2     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)
            return
        L30:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L33:
            r0 = move-exception
            java.lang.Object r1 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r1)
            com.apple.android.music.download.controller.a.f43027c = r3     // Catch: java.lang.Throwable -> L3f
            com.apple.android.music.download.controller.a.f43032h = r2     // Catch: java.lang.Throwable -> L3f
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r1)
            throw r0
        L3f:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L42:
            java.lang.Object r0 = com.apple.android.music.download.controller.a.f43034j
            monitor-enter(r0)
            com.apple.android.music.download.controller.a.f43027c = r3     // Catch: java.lang.Throwable -> L4d
            com.apple.android.music.download.controller.a.f43032h = r2     // Catch: java.lang.Throwable -> L4d
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r0)
        L4c:
            return
        L4d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public static final void u(p398t8.c r2) {
            if (r2 == 0) goto L2a
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            if (r0 == 0) goto L25
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L25
            s8.g r0 = r0.f43006a
            F.a r1 = r0.f75480h
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L25
            F.a r0 = r0.f75480h
            java.lang.Object r0 = r0.remove(r2)
            Ah.b r0 = (Ah.b) r0
            r0.dispose()
        L25:
            java.util.concurrent.ConcurrentLinkedQueue r0 = com.apple.android.music.download.controller.a.f43030f
            r0.remove(r2)
        L2a:
            return
    }
}
