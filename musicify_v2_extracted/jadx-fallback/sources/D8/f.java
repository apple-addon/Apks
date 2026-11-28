package D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D8.f f2775a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D8.c f2776b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, D8.b> f2777c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.InterfaceC1721r0> f2778d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.apple.android.medialibrary.library.MediaLibrary f2779e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f2780f = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper$1", f = "OfflineLyricsDownloaderWrapper.kt", l = {81}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<D8.c.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f2782b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                D8.f$a r1 = new D8.f$a
                r0 = 2
                r1.<init>(r0, r3)
                r1.f2782b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(D8.c.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                D8.c$a r1 = (D8.c.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                D8.f$a r0 = (D8.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2781a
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
                java.lang.Object r4 = r3.f2782b
                D8.c$a r4 = (D8.c.a) r4
                D8.f r1 = D8.f.f2775a
                java.lang.String r1 = r4.f2759a
                D8.c$b r1 = r4.f2760b
                java.util.Objects.toString(r1)
                D8.f r1 = D8.f.f2775a
                r3.f2781a = r2
                java.lang.Object r3 = D8.f.a(r1, r4, r3)
                if (r3 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                D8.f r0 = D8.f.f2775a
                return
        }
    }

    static {
            D8.f r0 = new D8.f
            r0.<init>()
            D8.f.f2775a = r0
            Nj.D$a r0 = Nj.D.a.f13561a
            D8.f$b r1 = new D8.f$b
            r1.<init>(r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            r2 = 5
            r3 = 0
            Nj.C r0 = r0.v0(r2, r3)
            Nj.L0 r2 = Gj.p.c()
            ei.e r0 = ei.e.a.C0675a.c(r2, r0)
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            D8.c r1 = new D8.c
            r1.<init>(r0)
            D8.f.f2776b = r1
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            D8.f.f2777c = r2
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            D8.f.f2778d = r2
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            D8.f.f2779e = r2
            int r2 = Hj.a.f6551d
            r4 = 30
            Hj.c r2 = Hj.c.DAYS
            long r4 = Gj.C1149a.v(r4, r2)
            long r4 = Hj.a.n(r4)
            D8.f.f2780f = r4
            Qj.o0 r1 = r1.f2758b
            Qj.k0 r1 = com.apple.android.music.library3.Q0.e(r1)
            D8.f$a r2 = new D8.f$a
            r4 = 2
            r2.<init>(r4, r3)
            Qj.b0 r3 = new Qj.b0
            r3.<init>(r1, r2)
            com.apple.android.music.library3.Q0.B(r3, r0)
            return
    }

    public static final java.lang.Object a(D8.f r7, D8.c.a r8, p150gi.c r9) {
            r7.getClass()
            boolean r0 = r9 instanceof D8.g
            if (r0 == 0) goto L16
            r0 = r9
            D8.g r0 = (D8.g) r0
            int r1 = r0.f2786d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f2786d = r1
            goto L1b
        L16:
            D8.g r0 = new D8.g
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.f2784b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2786d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, D8.b> r3 = D8.f.f2777c
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.String r7 = r0.f2783a
            p020ai.r.b(r9)
            goto L5f
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            p020ai.r.b(r9)
            java.lang.String r9 = r8.f2759a
            java.lang.Object r2 = r3.get(r9)
            D8.b r2 = (D8.b) r2
            if (r2 == 0) goto L46
            com.apple.android.music.model.BaseContentItem r2 = r2.f2754a
            goto L47
        L46:
            r2 = 0
        L47:
            D8.c$b r5 = D8.c.b.FAILED
            D8.c$b r6 = r8.f2760b
            java.lang.String r8 = r8.f2761c
            if (r6 != r5) goto L53
            d(r8)
            goto L60
        L53:
            r0.f2783a = r9
            r0.f2786d = r4
            java.lang.Object r7 = r7.e(r2, r8, r0)
            if (r7 != r1) goto L5e
            return r1
        L5e:
            r7 = r9
        L5f:
            r9 = r7
        L60:
            r3.remove(r9)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r7 = D8.f.f2778d
            r7.remove(r9)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static void b(D8.b r7) {
            com.apple.android.music.model.BaseContentItem r0 = r7.f2754a
            java.lang.String r1 = r0.getId()
            r0.getTitle()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, D8.b> r0 = D8.f.f2777c
            boolean r2 = r0.containsKey(r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r3 = D8.f.f2778d
            if (r2 == 0) goto L2a
            boolean r2 = r3.containsKey(r1)
            if (r2 == 0) goto L29
            java.lang.Object r2 = r3.get(r1)
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            if (r2 == 0) goto L29
            boolean r2 = r2.e0()
            r4 = 1
            if (r2 != r4) goto L29
            goto L2a
        L29:
            return
        L2a:
            r0.put(r1, r7)
            D8.c r0 = D8.f.f2776b
            r0.getClass()
            D8.f r2 = D8.f.f2775a
            r2.getClass()
            java.lang.String r2 = c()
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            D8.d r5 = new D8.d
            r6 = 0
            r5.<init>(r7, r0, r2, r6)
            Uj.d r7 = r0.f2757a
            r0 = 2
            Nj.J0 r7 = Nj.C1699g.c(r7, r4, r6, r5, r0)
            r3.put(r1, r7)
            return
    }

    public static java.lang.String c() {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "SHA-256"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            byte[] r0 = r0.getBytes(r2)
            java.lang.String r2 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            byte[] r0 = r1.digest(r0)
            java.lang.String r1 = "digest(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r1 = r0.length
            java.lang.String r2 = ""
            r3 = 0
        L2e:
            if (r3 >= r1) goto L4c
            r4 = r0[r3]
            java.lang.Byte r4 = java.lang.Byte.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r5 = 1
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            java.lang.String r5 = "%02x"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            java.lang.String r2 = A.c.d(r2, r4)
            int r3 = r3 + 1
            goto L2e
        L4c:
            return r2
    }

    public static void d(java.lang.String r1) {
            if (r1 == 0) goto L17
            int r0 = r1.length()
            if (r0 != 0) goto L9
            goto L17
        L9:
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L17
            r0.delete()
        L17:
            return
    }

    public final java.lang.Object e(com.apple.android.music.model.BaseContentItem r18, java.lang.String r19, p150gi.c r20) {
            r17 = this;
            r0 = r17
            r1 = r20
            boolean r2 = r1 instanceof D8.h
            if (r2 == 0) goto L18
            r2 = r1
            D8.h r2 = (D8.h) r2
            int r3 = r2.f2791e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f2791e = r3
        L16:
            r13 = r2
            goto L1e
        L18:
            D8.h r2 = new D8.h
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r13.f2789c
            fi.a r14 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r13.f2791e
            r15 = 1
            if (r2 == 0) goto L40
            if (r2 != r15) goto L38
            java.lang.String r0 = r13.f2788b
            D8.f r2 = r13.f2787a
            p020ai.r.b(r1)
            r16 = r1
            r1 = r0
            r0 = r2
            r2 = r16
            goto L136
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            p020ai.r.b(r1)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L14c
            r5 = r1
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r1 = r5.isReady()
            if (r1 == 0) goto L14c
            if (r19 == 0) goto L14c
            int r1 = r19.length()
            if (r1 != 0) goto L5c
            goto L14c
        L5c:
            M6.a r1 = new M6.a
            M6.d r2 = M6.d.a(r18)
            java.lang.String r3 = "create(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            M6.b r9 = M6.b.LYRICS
            com.apple.android.music.storeapi.model.BagConfig r3 = H.C1151a.b()
            r4 = 0
            if (r3 == 0) goto L75
            java.lang.String r3 = r3.getOfflineLyricsTTL()
            goto L76
        L75:
            r3 = r4
        L76:
            long r6 = D8.f.f2780f
            if (r3 == 0) goto Ldf
            int r8 = r3.length()
            if (r8 != 0) goto L81
            goto Ldf
        L81:
            D8.a r8 = D8.a.f2753a
            r8.getClass()
            java.lang.String r8 = "PT"
            r10 = 0
            boolean r8 = Gj.w.E(r3, r8, r10)
            if (r8 == 0) goto L94
            java.lang.Long r4 = D8.a.a(r3)
            goto Ld9
        L94:
            java.lang.String r8 = "P"
            boolean r11 = Gj.w.E(r3, r8, r10)
            if (r11 == 0) goto Ld9
            r4 = 84
            r11 = 6
            int r4 = Gj.A.N(r3, r4, r10, r11)
            r11 = -1
            if (r4 == r11) goto Ld1
            java.lang.String r10 = r3.substring(r10, r4)
            java.lang.String r11 = "substring(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            int r12 = r3.length()
            java.lang.String r3 = r3.substring(r4, r12)
            kotlin.jvm.internal.l.f(r3, r11)
            java.lang.String r3 = r8.concat(r3)
            long r10 = D8.a.b(r10)
            java.lang.Long r3 = D8.a.a(r3)
            if (r3 == 0) goto Lcd
            long r3 = r3.longValue()
            goto Lcf
        Lcd:
            r3 = 0
        Lcf:
            long r10 = r10 + r3
            goto Ld5
        Ld1:
            long r10 = D8.a.b(r3)
        Ld5:
            java.lang.Long r4 = java.lang.Long.valueOf(r10)
        Ld9:
            if (r4 == 0) goto Ldf
            long r6 = r4.longValue()
        Ldf:
            long r3 = java.lang.System.currentTimeMillis()
            long r10 = r3 + r6
            r6 = 0
            r8 = 0
            r3 = r5
            r4 = 0
            r12 = 28
            r18 = r3
            r3 = r19
            r1.<init>(r2, r3, r4, r6, r8, r9, r10, r12)
            r16 = r3
            r3 = r1
            r1 = r16
            boolean r2 = r18.isReady()
            if (r2 == 0) goto L10e
            r5 = r18
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r5.f37778g
            com.apple.android.medialibrary.library.MediaLibrary$d r4 = com.apple.android.medialibrary.library.MediaLibrary.d.SourceLibraryPage
            E6.a r6 = r5.f37775d
            E5.b r7 = r5.f37776e
            Mh.g r2 = I6.C1314j.v(r2, r3, r4, r5, r6, r7)
            goto L129
        L10e:
            r5 = r18
            A6.b r2 = new A6.b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "setItemLyricsDownloaded() error, state = "
            r3.<init>(r4)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r5.f37779h
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            Mh.h r2 = p522zh.m.e(r2)
        L129:
            r13.f2787a = r0
            r13.f2788b = r1
            r13.f2791e = r15
            java.lang.Object r2 = p515z9.j.b(r2, r13)
            if (r2 != r14) goto L136
            return r14
        L136:
            java.lang.String r3 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()
            com.apple.android.medialibrary.results.SVMediaError$a r3 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r2 == r3) goto L151
            r0.getClass()
            d(r1)
            goto L151
        L14c:
            r1 = r19
            d(r1)
        L151:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
