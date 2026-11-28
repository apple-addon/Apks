package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3946m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f46984A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f46985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J4.A1.b f46986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.utils.C4177u0 f46987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.player.mediarouter.cast.MusicTokenProvider f46988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p060ce.C3202b f46989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.player.C3946m0.b f46990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.player.C3946m0.a f46991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.playback.controller.MediaPlayerController f46992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Y9.f f46993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Mf.f f46994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.playback.RecentlyPlayedMediaProvider f46995k;
    public final com.apple.android.music.playback.BrowserMediaProvider[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.player.C3946m0.c> f46996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ah.a f46997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final java.util.List<J4.C1394f> f46998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.List<J4.C1394f> f46999p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final java.util.List<J4.C1394f> f47000q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final java.util.List<J4.C1394f> f47001r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final java.util.List<J4.C1394f> f47002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.util.List<J4.C1394f> f47003t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final java.util.List<java.util.List<J4.C1394f>> f47004u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final J4.s4 f47005v;
    public final J4.s4 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Uj.C2505d f47006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Oj.d f47007y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Uj.C2505d f47008z;

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p060ce.InterfaceC3211k<p060ce.C3205e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f47009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.C3946m0 f47011c;

        public a(com.apple.android.music.player.C3946m0 r1) {
                r0 = this;
                r0.<init>()
                r0.f47011c = r1
                java.lang.Class<com.apple.android.music.player.m0$a> r1 = com.apple.android.music.player.C3946m0.a.class
                java.lang.String r1 = r1.getSimpleName()
                r0.f47009a = r1
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionEnded(p060ce.AbstractC3209i r3, int r4) {
                r2 = this;
                ce.e r3 = (p060ce.C3205e) r3
                java.lang.String r4 = "castSession"
                kotlin.jvm.internal.l.g(r3, r4)
                com.apple.android.music.player.m0 r3 = r2.f47011c
                Uj.d r4 = r3.f47008z
                com.apple.android.music.player.i0 r0 = new com.apple.android.music.player.i0
                r1 = 0
                r0.<init>(r2, r3, r1)
                r2 = 3
                Nj.C1699g.c(r4, r1, r1, r0, r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionEnding(p060ce.AbstractC3209i r1) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                java.lang.String r0 = "castSession"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionResumeFailed(p060ce.AbstractC3209i r1, int r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                java.lang.String r0 = "castSession"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionResumed(p060ce.AbstractC3209i r3, boolean r4) {
                r2 = this;
                ce.e r3 = (p060ce.C3205e) r3
                java.lang.String r4 = "castSession"
                kotlin.jvm.internal.l.g(r3, r4)
                com.apple.android.music.player.m0 r3 = r2.f47011c
                Uj.d r4 = r3.f47008z
                com.apple.android.music.player.j0 r0 = new com.apple.android.music.player.j0
                r1 = 0
                r0.<init>(r2, r3, r1)
                r2 = 3
                Nj.C1699g.c(r4, r1, r1, r0, r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionResuming(p060ce.AbstractC3209i r1, java.lang.String r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                java.lang.String r0 = "castSession"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "s"
                kotlin.jvm.internal.l.g(r2, r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionStartFailed(p060ce.AbstractC3209i r1, int r2) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                java.lang.String r0 = "castSession"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionStarted(p060ce.AbstractC3209i r3, java.lang.String r4) {
                r2 = this;
                ce.e r3 = (p060ce.C3205e) r3
                java.lang.String r0 = "castSession"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "s"
                kotlin.jvm.internal.l.g(r4, r0)
                com.google.android.gms.cast.CastDevice r3 = r3.j()
                r4 = 0
                if (r3 == 0) goto L16
                java.lang.String r3 = r3.f52752d
                goto L17
            L16:
                r3 = r4
            L17:
                com.apple.android.music.player.m0 r2 = r2.f47011c
                Uj.d r0 = r2.f47008z
                com.apple.android.music.player.k0 r1 = new com.apple.android.music.player.k0
                r1.<init>(r2, r3, r4)
                r3 = 3
                Nj.C1699g.c(r0, r4, r4, r1, r3)
                com.apple.android.music.player.C3946m0.a(r2)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionStarting(p060ce.AbstractC3209i r1) {
                r0 = this;
                ce.e r1 = (p060ce.C3205e) r1
                java.lang.String r0 = "castSession"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionSuspended(p060ce.AbstractC3209i r3, int r4) {
                r2 = this;
                ce.e r3 = (p060ce.C3205e) r3
                java.lang.String r4 = "castSession"
                kotlin.jvm.internal.l.g(r3, r4)
                com.apple.android.music.player.m0 r3 = r2.f47011c
                Uj.d r4 = r3.f47008z
                com.apple.android.music.player.l0 r0 = new com.apple.android.music.player.l0
                r1 = 0
                r0.<init>(r2, r3, r1)
                r2 = 3
                Nj.C1699g.c(r4, r1, r1, r0, r2)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends p060ce.AbstractC3213m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.C3946m0 f47012a;

        public b(com.apple.android.music.player.C3946m0 r1) {
                r0 = this;
                r0.f47012a = r1
                r0.<init>()
                return
        }

        @Override // p060ce.AbstractC3213m
        public final void onTransferFailed(int r1, int r2) {
                r0 = this;
                return
        }

        @Override // p060ce.AbstractC3213m
        public final void onTransferred(int r2, p038be.C3128q r3) {
                r1 = this;
                java.lang.String r0 = "sessionState"
                kotlin.jvm.internal.l.g(r3, r0)
                r3 = 1
                if (r2 != r3) goto Ld
                com.apple.android.music.player.m0 r1 = r1.f47012a
                com.apple.android.music.player.C3946m0.i(r1, r3)
            Ld:
                return
        }

        @Override // p060ce.AbstractC3213m
        public final void onTransferring(int r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void d(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.controller.MediaPlayerController r2);

        void g(Y9.f r1);
    }

    public C3946m0(com.apple.android.music.player.MediaPlaybackService r19, android.os.Handler r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = 2
            r4 = 1
            r5 = 0
            java.lang.String r6 = "serviceHandler"
            kotlin.jvm.internal.l.g(r2, r6)
            r0.<init>()
            r0.f46985a = r2
            com.apple.android.music.utils.u0 r6 = new com.apple.android.music.utils.u0
            r6.<init>(r1)
            r0.f46987c = r6
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r6 = new com.apple.android.music.player.mediarouter.cast.MusicTokenProvider
            r6.<init>()
            r0.f46988d = r6
            com.apple.android.music.playback.controller.MediaPlayerController r2 = com.apple.android.music.playback.controller.MediaPlayerControllerFactory.createLocalController(r2)
            java.lang.String r6 = "createLocalController(...)"
            kotlin.jvm.internal.l.f(r2, r6)
            r0.f46992h = r2
            Mf.f r2 = new Mf.f
            r2.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r2.f12490b = r6
            com.apple.android.music.playback.controller.MediaPlayerController r7 = r0.f46992h
            r2.f12489a = r7
            if (r7 != 0) goto L3f
            goto L57
        L3f:
            java.util.Iterator r7 = r6.iterator()
        L43:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L57
            java.lang.Object r8 = r7.next()
            com.apple.android.music.player.F0 r8 = (com.apple.android.music.player.F0) r8
            java.lang.Object r9 = r2.f12489a
            com.apple.android.music.playback.controller.MediaPlayerController r9 = (com.apple.android.music.playback.controller.MediaPlayerController) r9
            r8.a(r9)
            goto L43
        L57:
            com.apple.android.music.player.B0 r7 = new com.apple.android.music.player.B0
            r7.<init>()
            r8 = 0
            r7.f45930a = r8
            r6.add(r7)
            java.lang.Object r6 = r2.f12489a
            com.apple.android.music.playback.controller.MediaPlayerController r6 = (com.apple.android.music.playback.controller.MediaPlayerController) r6
            if (r6 == 0) goto L6f
            r6.removeListener(r7)
            r6.addListener(r7)
        L6f:
            r0.f46994j = r2
            b7.b r2 = new b7.b
            r2.<init>(r1)
            com.apple.android.music.playback.RecentlyPlayedMediaProvider r6 = new com.apple.android.music.playback.RecentlyPlayedMediaProvider
            r6.<init>(r1)
            r0.f46995k = r6
            com.apple.android.music.playback.BrowserMediaProvider[] r7 = new com.apple.android.music.playback.BrowserMediaProvider[r3]
            r7[r5] = r6
            r7[r4] = r2
            r0.l = r7
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            r0.f46996m = r2
            Ah.a r2 = new Ah.a
            r2.<init>()
            r0.f46997n = r2
            J4.f$a r2 = new J4.f$a
            r2.<init>(r5)
            r6 = 2131232493(0x7f0806ed, float:1.8081097E38)
            r2.f8556d = r6
            r6 = 2132019726(0x7f140a0e, float:1.9677795E38)
            java.lang.String r7 = r1.getString(r6)
            r2.f8558f = r7
            J4.r4 r7 = new J4.r4
            android.os.Bundle r8 = android.os.Bundle.EMPTY
            java.lang.String r9 = "com.apple.android.music.playback.action.SHUFFLE"
            r7.<init>(r9, r8)
            r2.d(r7)
            J4.f r2 = r2.a()
            J4.f$a r7 = new J4.f$a
            r7.<init>(r5)
            r10 = 2131232494(0x7f0806ee, float:1.8081099E38)
            r7.f8556d = r10
            java.lang.String r6 = r1.getString(r6)
            r7.f8558f = r6
            J4.r4 r6 = new J4.r4
            r6.<init>(r9, r8)
            r7.d(r6)
            J4.f r6 = r7.a()
            J4.f[] r2 = new J4.C1394f[]{r2, r6}
            java.util.List r2 = p042bi.o.t(r2)
            r0.f46998o = r2
            J4.f$a r6 = new J4.f$a
            r6.<init>(r5)
            r7 = 2131232813(0x7f08082d, float:1.8081746E38)
            r6.f8556d = r7
            r7 = 2132018520(0x7f140558, float:1.9675349E38)
            java.lang.String r9 = r1.getString(r7)
            r6.f8558f = r9
            J4.r4 r9 = new J4.r4
            java.lang.String r10 = "com.apple.android.music.playback.action.FAVORITE"
            r9.<init>(r10, r8)
            r6.d(r9)
            J4.f r6 = r6.a()
            J4.f$a r9 = new J4.f$a
            r9.<init>(r5)
            r11 = 2131232814(0x7f08082e, float:1.8081748E38)
            r9.f8556d = r11
            java.lang.String r7 = r1.getString(r7)
            r9.f8558f = r7
            J4.r4 r7 = new J4.r4
            r7.<init>(r10, r8)
            r9.d(r7)
            J4.f r7 = r9.a()
            J4.f[] r6 = new J4.C1394f[]{r6, r7}
            java.util.List r6 = p042bi.o.t(r6)
            r0.f46999p = r6
            J4.f$a r7 = new J4.f$a
            r7.<init>(r5)
            r9 = 2131232488(0x7f0806e8, float:1.8081087E38)
            r7.f8556d = r9
            r9 = 2132017696(0x7f140220, float:1.9673678E38)
            java.lang.String r10 = r1.getString(r9)
            r7.f8558f = r10
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            java.lang.String r11 = "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED"
            r10.putBoolean(r11, r5)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            J4.r4 r12 = new J4.r4
            java.lang.String r13 = "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK"
            r12.<init>(r13, r10)
            r7.d(r12)
            J4.f r7 = r7.a()
            J4.f$a r10 = new J4.f$a
            r10.<init>(r5)
            r12 = 2131232487(0x7f0806e7, float:1.8081085E38)
            r10.f8556d = r12
            java.lang.String r9 = r1.getString(r9)
            r10.f8558f = r9
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            r9.putBoolean(r11, r4)
            J4.r4 r11 = new J4.r4
            r11.<init>(r13, r9)
            r10.d(r11)
            J4.f r9 = r10.a()
            J4.f[] r7 = new J4.C1394f[]{r7, r9}
            java.util.List r7 = p042bi.o.t(r7)
            r0.f47000q = r7
            J4.f$a r9 = new J4.f$a
            r9.<init>(r5)
            r10 = 2131232486(0x7f0806e6, float:1.8081083E38)
            r9.f8556d = r10
            r10 = 2132017538(0x7f140182, float:1.9673357E38)
            java.lang.String r10 = r1.getString(r10)
            r9.f8558f = r10
            J4.r4 r10 = new J4.r4
            java.lang.String r11 = "com.apple.android.music.playback.action.ADD_TO_LIBRARY"
            r10.<init>(r11, r8)
            r9.d(r10)
            J4.f r9 = r9.a()
            J4.f$a r10 = new J4.f$a
            r10.<init>(r5)
            r11 = 2131231499(0x7f08030b, float:1.807908E38)
            r10.f8556d = r11
            r11 = 2132018227(0x7f140433, float:1.9674755E38)
            java.lang.String r11 = r1.getString(r11)
            r10.f8558f = r11
            J4.r4 r11 = new J4.r4
            java.lang.String r12 = "com.apple.android.music.playback.action.REMOVE_FROM_LIBRARY"
            r11.<init>(r12, r8)
            r10.d(r11)
            J4.f r10 = r10.a()
            J4.f[] r9 = new J4.C1394f[]{r9, r10}
            java.util.List r9 = p042bi.o.t(r9)
            r0.f47001r = r9
            J4.f$a r10 = new J4.f$a
            r10.<init>(r5)
            r11 = 2131232489(0x7f0806e9, float:1.8081089E38)
            r10.f8556d = r11
            r11 = 2132018091(0x7f1403ab, float:1.9674479E38)
            java.lang.String r11 = r1.getString(r11)
            r10.f8558f = r11
            J4.r4 r11 = new J4.r4
            java.lang.String r12 = "com.apple.android.music.playback.action.CREATE_STATION"
            r11.<init>(r12, r8)
            r10.d(r11)
            J4.f r10 = r10.a()
            java.util.List r10 = Bd.c.l(r10)
            r0.f47002s = r10
            J4.f$a r11 = new J4.f$a
            r11.<init>(r5)
            r12 = 2131232491(0x7f0806eb, float:1.8081093E38)
            r11.f8556d = r12
            r12 = 2132019331(0x7f140883, float:1.9676994E38)
            java.lang.String r14 = r1.getString(r12)
            r11.f8558f = r14
            J4.r4 r14 = new J4.r4
            java.lang.String r15 = "com.apple.android.music.playback.action.REPEAT"
            r14.<init>(r15, r8)
            r11.d(r14)
            J4.f r11 = r11.a()
            J4.f$a r14 = new J4.f$a
            r14.<init>(r5)
            r16 = r3
            r3 = 2131232490(0x7f0806ea, float:1.808109E38)
            r14.f8556d = r3
            java.lang.String r3 = r1.getString(r12)
            r14.f8558f = r3
            J4.r4 r3 = new J4.r4
            r3.<init>(r15, r8)
            r14.d(r3)
            J4.f r3 = r14.a()
            J4.f$a r14 = new J4.f$a
            r14.<init>(r5)
            r17 = r4
            r4 = 2131232492(0x7f0806ec, float:1.8081095E38)
            r14.f8556d = r4
            java.lang.String r4 = r1.getString(r12)
            r14.f8558f = r4
            J4.r4 r4 = new J4.r4
            r4.<init>(r15, r8)
            r14.d(r4)
            J4.f r4 = r14.a()
            J4.f[] r3 = new J4.C1394f[]{r11, r3, r4}
            java.util.List r3 = p042bi.o.t(r3)
            r0.f47003t = r3
            r4 = 6
            java.util.List[] r4 = new java.util.List[r4]
            r4[r5] = r6
            r4[r17] = r2
            r4[r16] = r7
            r2 = 3
            r4[r2] = r9
            r2 = 4
            r4[r2] = r10
            r2 = 5
            r4[r2] = r3
            java.util.List r2 = p042bi.o.t(r4)
            r0.f47004u = r2
            J4.s4 r3 = J4.C1452q2.c.f8951f
            r3.getClass()
            java.util.HashSet r4 = new java.util.HashSet
            Uf.L<J4.r4> r3 = r3.f9002a
            r4.<init>(r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L282:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2a8
            java.lang.Object r3 = r2.next()
            java.util.List r3 = (java.util.List) r3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L294:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L282
            java.lang.Object r6 = r3.next()
            J4.f r6 = (J4.C1394f) r6
            J4.r4 r6 = r6.f8543a
            if (r6 == 0) goto L294
            r4.add(r6)
            goto L294
        L2a8:
            java.util.Iterator r2 = r4.iterator()
        L2ac:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2c2
            java.lang.Object r3 = r2.next()
            J4.r4 r3 = (J4.r4) r3
            int r6 = r3.f8989a
            r7 = 50005(0xc355, float:7.0072E-41)
            if (r6 != r7) goto L2ac
            r4.remove(r3)
        L2c2:
            J4.s4 r2 = new J4.s4
            r2.<init>(r4)
            r0.f47005v = r2
            J4.s4 r2 = J4.C1452q2.c.f8951f
            r2.getClass()
            java.util.HashSet r3 = new java.util.HashSet
            Uf.L<J4.r4> r2 = r2.f9002a
            r3.<init>(r2)
            J4.r4 r2 = new J4.r4
            android.os.Bundle r4 = android.os.Bundle.EMPTY
            java.lang.String r6 = "com.apple.android.music.playback.action.PLAY_PROVIDER"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            r2.<init>(r13, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.REMOVE_QUEUE_ITEM"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.MOVE_QUEUE_ITEM"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_CLEAR_QUEUE_SECTION"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.COMMAND_SET_RADIO_LIKE_STATE"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.event.EVENT_WRANGLER_SESSION_CONNECTION_STATUS"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.COMMAND_LYRICS_DISPLAYED"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.command.SET_TEXT_TRACK"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.r4 r2 = new J4.r4
            java.lang.String r6 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"
            r2.<init>(r6, r4)
            r3.add(r2)
            J4.s4 r2 = new J4.s4
            r2.<init>(r3)
            r0.w = r2
            Uj.d r2 = Nj.H.b()
            r0.f47006x = r2
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.player.p0 r3 = new com.apple.android.music.player.p0
            r3.<init>(r2)
            android.os.Handler r2 = r0.f46985a
            int r4 = Oj.f.f15195a
            Oj.d r4 = new Oj.d
            r6 = 0
            r4.<init>(r2, r6, r5)
            r0.f47007y = r4
            Nj.L0 r2 = Gj.p.c()
            ei.e r2 = r4.plus(r2)
            ei.e r2 = r2.plus(r3)
            Uj.d r2 = Nj.H.a(r2)
            r0.f47008z = r2
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r0.f46992h
            com.apple.android.music.playback.RecentlyPlayedMediaProvider r3 = r0.f46995k
            r2.addListener(r3)
            com.apple.android.music.player.X r2 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r0.f46992h
            r2.c(r3)
            android.content.Context r1 = r1.getApplicationContext()
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()
            Ve.F r1 = p060ce.C3202b.d(r1, r2)
            S.o1 r2 = new S.o1
            r3 = 7
            r2.<init>(r0, r3)
            J4.n1 r0 = new J4.n1
            r0.<init>(r2)
            r1.f(r0)
            return
    }

    public static final void a(com.apple.android.music.player.C3946m0 r3) {
            Ah.a r0 = r3.f46997n
            r0.d()
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r1 = r3.f46988d     // Catch: java.lang.Exception -> L1e
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L1e
            r2 = 0
            zh.m r1 = r1.fetchCastBag(r2)     // Catch: java.lang.Exception -> L1e
            G5.m r2 = new G5.m     // Catch: java.lang.Exception -> L1e
            r2.<init>(r3)     // Catch: java.lang.Exception -> L1e
            Fh.a$j r3 = Fh.a.f4432e     // Catch: java.lang.Exception -> L1e
            Hh.f r3 = r1.j(r2, r3)     // Catch: java.lang.Exception -> L1e
            r0.c(r3)     // Catch: java.lang.Exception -> L1e
            return
        L1e:
            r3 = move-exception
            r3.getMessage()
            java.lang.String r3 = "com.apple.music.Chromecast"
            r0 = 0
            p202ja.T.f(r3, r0)
            return
    }

    public static void i(com.apple.android.music.player.C3946m0 r7, boolean r8) {
            r7.getClass()
            com.apple.android.music.player.t0 r0 = new com.apple.android.music.player.t0
            r6 = 0
            r3 = 0
            r4 = -1
            r5 = 1
            r2 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 0
            Uj.d r8 = r2.f47008z
            r1 = 3
            Nj.C1699g.c(r8, r7, r7, r0, r1)
            return
    }

    public final void b() {
            r2 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r2 = r2.f46985a
            android.os.Looper r2 = r2.getLooper()
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L11
            return
        L11:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            java.lang.String r0 = "Called on wrong thread: "
            java.lang.String r1 = ", expected service handler looper"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }

    public final java.util.ArrayList c() {
            r9 = this;
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r9.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getCurrentItem()
            if (r0 == 0) goto Ld
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            goto Le
        Ld:
            r0 = 0
        Le:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r9.f()
            r3 = 2
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L4e
            int r6 = r0.getType()
            if (r6 == r5) goto L28
            int r6 = r0.getType()
            if (r6 != r3) goto L4e
        L28:
            java.lang.String r6 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            java.lang.Integer r6 = r9.e(r6)
            com.apple.android.medialibrary.library.MediaLibrary$f r7 = com.apple.android.medialibrary.library.MediaLibrary.f.Liked
            int r7 = r7.e()
            java.util.List<J4.f> r8 = r9.f46999p
            if (r6 != 0) goto L39
            goto L47
        L39:
            int r6 = r6.intValue()
            if (r6 != r7) goto L47
            java.lang.Object r6 = r8.get(r5)
            r1.add(r6)
            goto L4e
        L47:
            java.lang.Object r6 = r8.get(r4)
            r1.add(r6)
        L4e:
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r9.f46992h
            boolean r6 = r6.canSetShuffleMode()
            if (r6 == 0) goto L6f
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r9.f46992h
            int r6 = r6.getShuffleMode()
            java.util.List<J4.f> r7 = r9.f46998o
            if (r6 != r5) goto L68
            java.lang.Object r6 = r7.get(r5)
            r1.add(r6)
            goto L6f
        L68:
            java.lang.Object r6 = r7.get(r4)
            r1.add(r6)
        L6f:
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r9.f46992h
            boolean r6 = r6.canSetRepeatMode()
            if (r6 == 0) goto L9d
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r9.f46992h
            int r6 = r6.getRepeatMode()
            java.util.List<J4.f> r7 = r9.f47003t
            if (r6 == 0) goto L96
            if (r6 == r5) goto L8e
            if (r6 == r3) goto L86
            goto L9d
        L86:
            java.lang.Object r6 = r7.get(r5)
            r1.add(r6)
            goto L9d
        L8e:
            java.lang.Object r6 = r7.get(r3)
            r1.add(r6)
            goto L9d
        L96:
            java.lang.Object r6 = r7.get(r4)
            r1.add(r6)
        L9d:
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r9.f46992h
            boolean r6 = r6.canSetContinuousPlaybackMode()
            if (r6 == 0) goto Lbe
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r9.f46992h
            int r6 = r6.getContinuousPlaybackState()
            java.util.List<J4.f> r7 = r9.f47000q
            if (r6 != r3) goto Lb7
            java.lang.Object r5 = r7.get(r4)
            r1.add(r5)
            goto Lbe
        Lb7:
            java.lang.Object r5 = r7.get(r5)
            r1.add(r5)
        Lbe:
            if (r0 == 0) goto Le5
            java.lang.String r5 = r0.getSubscriptionStoreId()
            if (r5 == 0) goto Le5
            int r5 = r0.getType()
            r6 = 6
            if (r5 == r6) goto Le5
            java.lang.String r5 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
            java.lang.Integer r5 = r9.e(r5)
            if (r5 != 0) goto Ld6
            goto Le5
        Ld6:
            int r5 = r5.intValue()
            if (r5 != r3) goto Le5
            java.util.List<J4.f> r3 = r9.f47001r
            java.lang.Object r3 = r3.get(r4)
            r1.add(r3)
        Le5:
            if (r2 == 0) goto Le8
            goto Lff
        Le8:
            if (r0 == 0) goto Lff
            java.lang.String r2 = r0.getSubscriptionStoreId()
            if (r2 == 0) goto Lff
            boolean r0 = r0.hasDynamicMetadata()
            if (r0 != 0) goto Lff
            java.util.List<J4.f> r9 = r9.f47002s
            java.lang.Object r9 = r9.get(r4)
            r1.add(r9)
        Lff:
            return r1
    }

    public final z3.F.a d() {
            r8 = this;
            boolean r0 = r8.f()
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r8.f46992h
            boolean r1 = r1.canSkipToNextItem()
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r8.f46992h
            boolean r2 = r2.canSkipToPreviousItem()
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L1f
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r8.f46992h
            boolean r2 = r2.canSeek()
            if (r2 == 0) goto L1d
            goto L1f
        L1d:
            r2 = r3
            goto L20
        L1f:
            r2 = r4
        L20:
            z3.F$a$a r5 = new z3.F$a$a
            r5.<init>()
            int[] r6 = z3.F.a.C0915a.f86460b
            z3.q$a r7 = r5.f86461a
            r7.c(r6)
            if (r0 != 0) goto L33
            if (r1 != 0) goto L31
            goto L33
        L31:
            r6 = r3
            goto L34
        L33:
            r6 = r4
        L34:
            r7 = 9
            r5.c(r7, r6)
            if (r0 != 0) goto L40
            if (r1 != 0) goto L3e
            goto L40
        L3e:
            r1 = r3
            goto L41
        L40:
            r1 = r4
        L41:
            r6 = 8
            r5.c(r6, r1)
            if (r0 != 0) goto L4d
            if (r2 != 0) goto L4b
            goto L4d
        L4b:
            r1 = r3
            goto L4e
        L4d:
            r1 = r4
        L4e:
            r6 = 7
            r5.c(r6, r1)
            if (r0 != 0) goto L56
            if (r2 != 0) goto L57
        L56:
            r3 = r4
        L57:
            r1 = 6
            r5.c(r1, r3)
            r1 = 12
            r5.c(r1, r0)
            r1 = 11
            r5.c(r1, r0)
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r8.f46992h
            boolean r0 = r0.canSetRepeatMode()
            r0 = r0 ^ r4
            r1 = 15
            r5.c(r1, r0)
            com.apple.android.music.playback.controller.MediaPlayerController r8 = r8.f46992h
            boolean r8 = r8.canSetShuffleMode()
            r8 = r8 ^ r4
            r0 = 14
            r5.c(r0, r8)
            z3.F$a r8 = r5.b()
            return r8
    }

    public final java.lang.Integer e(java.lang.String r4) {
            r3 = this;
            J4.A1$b r3 = r3.f46986b
            r0 = 0
            if (r3 == 0) goto L18
            z3.F r3 = r3.c()
            if (r3 == 0) goto L18
            z3.w r3 = r3.c()
            if (r3 == 0) goto L18
            z3.y r3 = r3.f86992d
            if (r3 == 0) goto L18
            android.os.Bundle r3 = r3.f87167J
            goto L19
        L18:
            r3 = r0
        L19:
            if (r3 == 0) goto L2b
            boolean r1 = r3.containsKey(r4)
            r2 = 1
            if (r1 != r2) goto L2b
            int r3 = r3.getInt(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L2b:
            return r0
    }

    public final boolean f() {
            r0 = this;
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getCurrentItem()
            if (r0 == 0) goto L13
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            if (r0 == 0) goto L13
            boolean r0 = r0.isLiveRadio()
            return r0
        L13:
            r0 = 0
            return r0
    }

    public final void g() {
            r9 = this;
            r9.b()
            J4.A1$b r0 = r9.f46986b
            if (r0 == 0) goto L6d
            z3.F$a r1 = r9.d()
            java.util.ArrayList r2 = r9.c()
            J4.G2 r3 = r0.f8937a
            Uf.l0 r4 = r3.h()
            java.lang.String r5 = "getConnectedControllers(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r4.next()
            J4.q2$e r5 = (J4.C1452q2.e) r5
            boolean r6 = r3.o(r5)
            if (r6 != 0) goto L48
            r3.getClass()
            K4.B$b r6 = r5.f8957a
            K4.B$c r6 = r6.f10503a
            java.lang.String r6 = r6.f10504a
            java.lang.String r7 = "com.google.android.projection.gearhead"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L42
            goto L48
        L42:
            J4.s4 r6 = r9.w
            r0.d(r5, r6, r1)
            goto L1e
        L48:
            Uf.E r6 = Uf.E.y(r2)
            boolean r7 = r3.o(r5)
            if (r7 == 0) goto L5e
            J4.a3 r7 = r3.f8084h
            r7.w = r6
            r7.M()
            J4.n4 r8 = r3.f8095t
            r7.N(r8)
        L5e:
            J3.n r7 = new J3.n
            r8 = 3
            r7.<init>(r6, r8)
            r3.e(r5, r7)
            J4.s4 r6 = r9.f47005v
            r0.d(r5, r6, r1)
            goto L1e
        L6d:
            return
    }

    public final java.lang.Object h(com.apple.android.music.playback.controller.MediaPlayerController r10, boolean r11, p150gi.c r12) {
            r9 = this;
            boolean r0 = r12 instanceof com.apple.android.music.player.C3962q0
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.player.q0 r0 = (com.apple.android.music.player.C3962q0) r0
            int r1 = r0.f47060j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47060j = r1
            goto L18
        L13:
            com.apple.android.music.player.q0 r0 = new com.apple.android.music.player.q0
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f47058g
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47060j
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            long r9 = r0.f47057f
            int r11 = r0.f47056e
            int r1 = r0.f47055d
            boolean r2 = r0.f47054c
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r0.f47053b
            com.apple.android.music.player.m0 r0 = r0.f47052a
            p020ai.r.b(r12)
            goto L7c
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            p020ai.r.b(r12)
            r9.b()
            r10.getClass()
            com.apple.android.music.playback.controller.MediaPlayerController r12 = r9.f46992h
            r2 = 0
            r12.setTimedTextOutputHandler(r2, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r12 = r9.f46992h
            boolean r4 = r12 instanceof Y9.f
            int r12 = r12.getPlaybackState()
            com.apple.android.music.playback.controller.MediaPlayerController r5 = r9.f46992h
            long r5 = r5.getCurrentPosition()
            Xj.c r7 = Nj.Y.f13596a
            Oj.e r7 = Uj.q.f22955a
            com.apple.android.music.player.r0 r8 = new com.apple.android.music.player.r0
            r8.<init>(r9, r2)
            r0.f47052a = r9
            r0.f47053b = r10
            r0.f47054c = r11
            r0.f47055d = r4
            r0.f47056e = r12
            r0.f47057f = r5
            r0.f47060j = r3
            java.lang.Object r0 = Nj.C1699g.f(r7, r8, r0)
            if (r0 != r1) goto L76
            return r1
        L76:
            r0 = r9
            r2 = r11
            r11 = r12
            r1 = r4
            r4 = r10
            r9 = r5
        L7c:
            com.apple.android.music.playback.controller.MediaPlayerController r12 = r0.f46992h
            r12.stop()
            com.apple.android.music.playback.controller.MediaPlayerController r12 = r0.f46992h
            r0.f46992h = r4
            com.apple.android.music.player.X r5 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r0.f46992h
            r5.c(r6)
            java.util.concurrent.CopyOnWriteArrayList<com.apple.android.music.player.m0$c> r5 = r0.f46996m
            java.util.Iterator r5 = r5.iterator()
        L94:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto La6
            java.lang.Object r6 = r5.next()
            com.apple.android.music.player.m0$c r6 = (com.apple.android.music.player.C3946m0.c) r6
            com.apple.android.music.playback.controller.MediaPlayerController r7 = r0.f46992h
            r6.d(r12, r7)
            goto L94
        La6:
            J4.A1$b r12 = r0.f46986b
            if (r12 == 0) goto Lc2
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            J4.G2 r6 = r12.f8937a
            android.os.Bundle r6 = r6.f8076D
            r5.putAll(r6)
            com.apple.android.music.playback.controller.MediaPlayerController r6 = r0.f46992h
            boolean r6 = r6 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            java.lang.String r7 = "com.apple.android.music.IS_REMOTE_PLAYBACK"
            r5.putBoolean(r7, r6)
            r12.e(r5)
        Lc2:
            Mf.f r12 = r0.f46994j
            com.apple.android.music.playback.controller.MediaPlayerController r5 = r0.f46992h
            r12.f12489a = r5
            if (r5 != 0) goto Lcb
            goto Le7
        Lcb:
            java.lang.Object r5 = r12.f12490b
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.Iterator r5 = r5.iterator()
        Ld3:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Le7
            java.lang.Object r6 = r5.next()
            com.apple.android.music.player.F0 r6 = (com.apple.android.music.player.F0) r6
            java.lang.Object r7 = r12.f12489a
            com.apple.android.music.playback.controller.MediaPlayerController r7 = (com.apple.android.music.playback.controller.MediaPlayerController) r7
            r6.a(r7)
            goto Ld3
        Le7:
            boolean r12 = r4 instanceof Y9.f
            if (r12 != 0) goto Led
            if (r1 == 0) goto Lee
        Led:
            r11 = 3
        Lee:
            r4 = 0
            if (r11 == 0) goto L120
            if (r11 == r3) goto L10f
            r12 = 2
            if (r11 == r12) goto L120
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Default called. Old state is "
            r9.<init>(r10)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "m0"
            int r9 = android.util.Log.d(r10, r9)
            Nj.K.c(r9)
            goto L12e
        L10f:
            if (r2 == 0) goto L12e
            com.apple.android.music.playback.controller.MediaPlayerController r11 = r0.f46992h
            r11.play()
            com.apple.android.music.playback.controller.MediaPlayerController r11 = r0.f46992h
            long r9 = java.lang.Math.max(r4, r9)
            r11.seekToPosition(r9)
            goto L12e
        L120:
            com.apple.android.music.playback.controller.MediaPlayerController r11 = r0.f46992h
            long r9 = java.lang.Math.max(r4, r9)
            r11.seekToPosition(r9)
            com.apple.android.music.playback.controller.MediaPlayerController r9 = r0.f46992h
            r9.pause()
        L12e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public final void j(android.os.Bundle r5) {
            r4 = this;
            r4.b()
            J4.A1$b r0 = r4.f46986b
            if (r0 == 0) goto Lbc
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            J4.G2 r2 = r0.f8937a
            android.os.Bundle r2 = r2.f8076D
            r1.putAll(r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.canPrependToPlaybackQueue()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.canAddToQueueSection()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.canEditPlaybackQueue()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_EDIT_QUEUE"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.isLiveStream()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.canSetRadioLikeState()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.canSetContinuousPlaybackMode()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            int r2 = r2.getContinuousPlaybackState()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON"
            r1.putInt(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            int r2 = r2.getVocalAttenuationMode()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_MODE"
            r1.putInt(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            int r2 = r2.getVocalAttenuationState()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE"
            r1.putInt(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            float r2 = r2.getVocalAttenuationLevel()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_LEVEL"
            r1.putFloat(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            boolean r2 = r2.getQueueHasMultipleContainers()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_HAS_MULTIPLE_CONTAINERS"
            r1.putBoolean(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            java.lang.String r2 = r2.getSourceContainerTitle()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_SOURCE_CONTAINER_TITLE"
            r1.putString(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            int r2 = r2.getPlaybackQueueRepeatableItemCount()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_NUM_REPEATABLE_TRACKS"
            r1.putInt(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46992h
            int r2 = r2.getAudioVariant()
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT"
            r1.putInt(r3, r2)
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r4.f46992h
            com.apple.android.music.playback.player.PlaybackFormat r4 = r4.getCurrentPlaybackFormat()
            com.apple.android.music.playback.PlaybackExtras.putPlaybackFormat(r1, r4)
            r1.putAll(r5)
            r0.e(r1)
        Lbc:
            return
    }
}
