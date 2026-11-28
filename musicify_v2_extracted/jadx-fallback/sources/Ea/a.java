package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ea.a f3290a = null;

    /* JADX INFO: renamed from: Ea.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0036a implements Ea.b.InterfaceC0038b, p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<androidx.fragment.app.ActivityC2871t> f3291a;

        /* JADX INFO: renamed from: Ea.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0037a implements z3.F.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final J4.C1483x f3292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Ea.a.C0036a f3293b;

            public C0037a(Ea.a.C0036a r2, J4.C1483x r3) {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = "mediaBrowser"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.f3293b = r2
                    r1.f3292a = r3
                    return
            }

            @Override // z3.F.c
            public final void onMediaMetadataChanged(p509z3.y r6) {
                    r5 = this;
                    java.lang.String r0 = "metadata"
                    kotlin.jvm.internal.l.g(r6, r0)
                    android.os.Bundle r6 = r6.f87167J
                    if (r6 != 0) goto La
                    goto L65
                La:
                    java.lang.String r0 = "com.apple.android.music.PLAYBACK_FROM_SEARCH_URI"
                    boolean r1 = r6.containsKey(r0)
                    r2 = 0
                    J4.x r3 = r5.f3292a
                    Ea.a$a r4 = r5.f3293b
                    if (r1 == 0) goto L45
                    java.lang.String r6 = r6.getString(r0)
                    if (r6 == 0) goto L41
                    android.net.Uri r6 = android.net.Uri.parse(r6)
                    java.lang.ref.WeakReference<androidx.fragment.app.t> r0 = r4.f3291a
                    java.lang.Object r0 = r0.get()
                    androidx.fragment.app.t r0 = (androidx.fragment.app.ActivityC2871t) r0
                    if (r0 == 0) goto L38
                    boolean r1 = r0.isDestroyed()
                    if (r1 != 0) goto L38
                    boolean r1 = r0.isFinishing()
                    if (r1 != 0) goto L38
                    goto L39
                L38:
                    r0 = r2
                L39:
                    if (r0 != 0) goto L3c
                    goto L41
                L3c:
                    r1 = 12
                    com.apple.android.music.navigation.deeplink.C3836e.c(r6, r0, r2, r1)
                L41:
                    r3.m(r5)
                    return
                L45:
                    java.lang.String r0 = "com.apple.android.music.PLAYBACK_FROM_SEARCH_QUERY"
                    boolean r1 = r6.containsKey(r0)
                    if (r1 == 0) goto L65
                    java.lang.String r6 = r6.getString(r0)
                    if (r6 == 0) goto L62
                    int r0 = r6.length()
                    if (r0 <= 0) goto L5a
                    r2 = r6
                L5a:
                    if (r2 == 0) goto L62
                    r4.getClass()
                    Ea.a.C0036a.c(r2)
                L62:
                    r3.m(r5)
                L65:
                    return
            }
        }

        /* JADX INFO: renamed from: Ea.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Ea.b.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.fragment.app.ActivityC2871t f3294a;

            public b(androidx.fragment.app.ActivityC2871t r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f3294a = r1
                    return
            }

            @Override // Ea.b.a
            public final void a(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3) {
                    r2 = this;
                    if (r3 == 0) goto La
                    androidx.fragment.app.t r2 = r2.f3294a
                    r0 = 0
                    r1 = 24
                    com.apple.android.music.player.L0.E(r0, r1, r2, r3, r0)
                La:
                    return
            }
        }

        public C0036a(java.lang.ref.WeakReference<androidx.fragment.app.ActivityC2871t> r1) {
                r0 = this;
                r0.<init>()
                r0.f3291a = r1
                return
        }

        public static void c(java.lang.String r7) {
                com.apple.android.music.common.z r3 = com.apple.android.music.common.EnumC3570z.SEARCH
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.String r1 = "SEARCH_TERM"
                r0.<init>(r1, r7)
                kotlin.Pair[] r7 = new kotlin.Pair[]{r0}
                android.os.Bundle r2 = p352r2.c.a(r7)
                com.apple.android.music.navigation.deeplink.b r0 = new com.apple.android.music.navigation.deeplink.b
                r4 = 0
                r5 = 0
                r1 = 2131361928(0x7f0a0088, float:1.8343622E38)
                r6 = 24
                r0.<init>(r1, r2, r3, r4, r5, r6)
                Pj.c r7 = M9.p.f12363f
                r7.e(r0)
                return
        }

        @Override // Ea.b.InterfaceC0038b
        public final void a(com.apple.android.music.model.CollectionItemView r4) {
                r3 = this;
                java.lang.ref.WeakReference<androidx.fragment.app.t> r3 = r3.f3291a
                java.lang.Object r0 = r3.get()
                androidx.fragment.app.t r0 = (androidx.fragment.app.ActivityC2871t) r0
                r1 = 0
                if (r0 == 0) goto L18
                boolean r2 = r0.isDestroyed()
                if (r2 != 0) goto L18
                boolean r2 = r0.isFinishing()
                if (r2 != 0) goto L18
                goto L19
            L18:
                r0 = r1
            L19:
                if (r0 != 0) goto L1c
                goto L4f
            L1c:
                if (r4 == 0) goto L4f
                java.lang.String r4 = r4.getUrl()
                if (r4 != 0) goto L25
                goto L4f
            L25:
                android.net.Uri r4 = android.net.Uri.parse(r4)
                Ea.a$a$b r2 = new Ea.a$a$b
                r2.<init>(r0)
                Ea.b.i(r4, r2)
                java.lang.Object r3 = r3.get()
                androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
                if (r3 == 0) goto L46
                boolean r0 = r3.isDestroyed()
                if (r0 != 0) goto L46
                boolean r0 = r3.isFinishing()
                if (r0 != 0) goto L46
                goto L47
            L46:
                r3 = r1
            L47:
                if (r3 != 0) goto L4a
                goto L4f
            L4a:
                r0 = 12
                com.apple.android.music.navigation.deeplink.C3836e.c(r4, r3, r1, r0)
            L4f:
                return
        }

        @Override // Ea.b.InterfaceC0038b
        public final void b(java.lang.String r1) {
                r0 = this;
                if (r1 == 0) goto Lc
                int r0 = r1.length()
                if (r0 != 0) goto L9
                goto Lc
            L9:
                c(r1)
            Lc:
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(J4.C1483x r2) {
                r1 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r2, r0)
                Ea.a$a$a r0 = new Ea.a$a$a
                r0.<init>(r1, r2)
                r2.Y(r0)
                z3.y r1 = r2.i0()
                java.lang.String r2 = "getMediaMetadata(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r0.onMediaMetadataChanged(r1)
                return
        }
    }

    static {
            Ea.a r0 = new Ea.a
            r0.<init>()
            Ea.a.f3290a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<Ea.a> r1 = Ea.a.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }
}
