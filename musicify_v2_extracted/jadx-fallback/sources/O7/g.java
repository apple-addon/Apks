package O7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Dh.e<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile O7.g f14790f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f14791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f14792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O7.e[] f14793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xh.b f14795e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p522zh.o<java.util.List<p434v6.a.C0853a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O7.g f14796a;

        public a(O7.g r1) {
                r0 = this;
                r0.<init>()
                r0.f14796a = r1
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                O7.g r0 = r0.f14796a
                r0.f14792b = r1
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r1.printStackTrace()
                O7.g r0 = r0.f14796a
                r0.g()
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(java.lang.Object r4) {
                r3 = this;
                java.util.List r4 = (java.util.List) r4
                r4.size()
                O7.g r3 = r3.f14796a
                r0 = 2
                r3.f14794d = r0
                boolean r0 = r4.isEmpty()
                if (r0 != 0) goto L2f
                O7.b r0 = new O7.b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "FOUND "
                r1.<init>(r2)
                int r2 = r4.size()
                r1.append(r2)
                java.lang.String r2 = " corrupted artwork instances"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                p080dc.c.c(r0)
            L2f:
                Xh.b r0 = r3.f14795e
                O7.d r1 = new O7.d
                int r3 = r3.f14794d
                int r2 = r4.size()
                r4.size()
                r1.<init>(r3, r2, r4)
                r0.c(r1)
                return
        }
    }

    public g() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f14794d = r0
            Xh.b r0 = new Xh.b
            r0.<init>()
            r1.f14795e = r0
            return
    }

    public static java.util.LinkedList a(p434v6.a r8) {
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r1 = r8.f77394a
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4a
            java.lang.Object r2 = r1.next()
            M6.d r2 = (M6.d) r2
            java.util.Vector r3 = r8.a(r2)
            r4 = 0
        L20:
            int r5 = r3.size()
            if (r4 >= r5) goto Lf
            java.lang.Object r5 = r3.get(r4)
            v6.a$a r5 = (p434v6.a.C0853a) r5
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r6 = r2.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r6 = r6.get()
            long r6 = r6.itemID()
            r5.f77398d = r6
            r2.toString()
            com.apple.android.music.model.ArtworkVariantType r6 = r5.f77397c
            java.util.Objects.toString(r6)
            com.apple.android.music.model.ArtworkVariantType r7 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r6 != r7) goto L47
            r0.add(r5)
        L47:
            int r4 = r4 + 1
            goto L20
        L4a:
            return r0
    }

    public static java.util.LinkedList b(com.apple.android.medialibrary.results.l r11) {
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            if (r11 == 0) goto La8
            int r1 = r11.getItemCount()
            com.apple.android.medialibrary.results.l$a r2 = r11.f37825a
            java.util.Objects.toString(r2)
            r2 = 0
            r3 = r2
        L12:
            if (r3 >= r1) goto La8
            com.apple.android.music.model.CollectionItemView r4 = r11.getItemAtIndex(r3)
            long r5 = r4.getPersistentId()
            boolean r5 = p179i7.a.i(r5)
            r6 = 1
            if (r5 == 0) goto L95
            long r7 = r4.getPersistentId()
            r9 = 0
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 != 0) goto L2f
        L2d:
            r5 = r2
            goto L79
        L2f:
            java.io.File r5 = p179i7.a.c(r7)
            boolean r7 = r5.exists()
            if (r7 == 0) goto L2d
            java.io.File[] r5 = r5.listFiles()
            if (r5 == 0) goto L2d
            int r7 = r5.length
            if (r7 <= 0) goto L2d
            r7 = r2
        L43:
            int r8 = r5.length
            if (r7 >= r8) goto L2d
            r8 = r5[r7]
            if (r8 == 0) goto L71
            boolean r9 = r8.canRead()
            if (r9 != 0) goto L51
            goto L71
        L51:
            java.lang.String r9 = r8.getName()     // Catch: java.io.IOException -> L6d
            java.lang.String r10 = ".jpg"
            boolean r10 = r9.endsWith(r10)     // Catch: java.io.IOException -> L6d
            if (r10 != 0) goto L68
            java.lang.String r10 = ".jpeg"
            boolean r9 = r9.endsWith(r10)     // Catch: java.io.IOException -> L6d
            if (r9 == 0) goto L66
            goto L68
        L66:
            r8 = r2
            goto L72
        L68:
            boolean r8 = p179i7.a.j(r8)     // Catch: java.io.IOException -> L6d
            goto L72
        L6d:
            r8 = move-exception
            r8.printStackTrace()
        L71:
            r8 = r6
        L72:
            if (r8 == 0) goto L76
            r5 = r6
            goto L79
        L76:
            int r7 = r7 + 1
            goto L43
        L79:
            long r7 = r4.getPersistentId()
            boolean r7 = p179i7.a.h(r7)
            if (r5 != 0) goto L8e
            if (r7 != 0) goto L86
            goto L8e
        L86:
            r4.getContentType()
            r4.getPersistentId()
            r6 = r2
            goto L9b
        L8e:
            r4.getContentType()
            r4.getPersistentId()
            goto L9b
        L95:
            r4.getContentType()
            r4.getPersistentId()
        L9b:
            if (r6 == 0) goto La4
            M6.d r4 = M6.d.a(r4)
            r0.add(r4)
        La4:
            int r3 = r3 + 1
            goto L12
        La8:
            return r0
    }

    public static O7.g c() {
            O7.g r0 = O7.g.f14790f
            if (r0 != 0) goto L13
            java.lang.Class<O7.g> r0 = O7.g.class
            monitor-enter(r0)
            O7.g r1 = new O7.g     // Catch: java.lang.Throwable -> L10
            r1.<init>()     // Catch: java.lang.Throwable -> L10
            O7.g.f14790f = r1     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
        L13:
            O7.g r0 = O7.g.f14790f
            return r0
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) throws java.lang.Throwable {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
            java.util.Objects.toString(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r2 != r0) goto Lc
            r1.f()
        Lc:
            return
    }

    public final void d(java.util.List<p434v6.a.C0853a> r9) {
            r8 = this;
            r0 = 0
            Xh.b r1 = r8.f14795e
            if (r9 == 0) goto Ld8
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto Ld
            goto Ld8
        Ld:
            int r2 = r8.f14794d
            r3 = 2
            if (r2 == r3) goto L13
            return
        L13:
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r2.<init>()
            r3 = 3
            r8.f14794d = r3
            O7.d r4 = new O7.d
            r4.<init>(r3)
            r1.c(r4)
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            int r3 = p522zh.c.f87519a
            Ih.j r3 = new Ih.j
            java.util.List r1 = (java.util.List) r1
            r3.<init>(r1)
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            int r1 = r1.availableProcessors()
            java.lang.String r4 = "parallelism"
            com.apple.android.music.library3.librarypin.j.i(r1, r4)
            int r4 = p522zh.c.f87519a
            java.lang.String r5 = "prefetch"
            com.apple.android.music.library3.librarypin.j.i(r4, r5)
            Lh.a r6 = new Lh.a
            r6.<init>(r3, r1, r4)
            Oh.f r1 = Wh.a.f25062c
            java.lang.String r3 = "scheduler is null"
            java.util.Objects.requireNonNull(r1, r3)
            com.apple.android.music.library3.librarypin.j.i(r4, r5)
            Lh.c r3 = new Lh.c
            r3.<init>(r6, r1, r4)
            O7.f r1 = new O7.f
            r1.<init>(r8, r2, r9)
            Lh.b r4 = new Lh.b
            r4.<init>(r3, r1)
            Lh.c r1 = r4.f11779b
            Lh.a r3 = r1.f11792b
            int r3 = r3.f11761c
            r2.set(r3)
            O7.e[] r2 = new O7.e[r3]
            r8.f14793c = r2
            r2 = r0
        L6f:
            if (r2 >= r3) goto L7d
            O7.e[] r5 = r8.f14793c
            O7.e r6 = new O7.e
            r6.<init>()
            r5[r2] = r6
            int r2 = r2 + 1
            goto L6f
        L7d:
            O7.e[] r8 = r8.f14793c
            boolean r2 = r4.g1(r8)
            if (r2 != 0) goto L86
            goto Ld4
        L86:
            int r2 = r8.length
            zk.b[] r3 = new zk.b[r2]
            r5 = r0
        L8a:
            if (r5 >= r2) goto L98
            Lh.b$a r6 = new Lh.b$a
            r7 = r8[r5]
            r6.<init>(r7, r4)
            r3[r5] = r6
            int r5 = r5 + 1
            goto L8a
        L98:
            boolean r8 = r1.g1(r3)
            if (r8 != 0) goto L9f
            goto Ld4
        L9f:
            int r8 = r3.length
            zk.b[] r2 = new zk.b[r8]
            Oh.f r4 = r1.f11793c
            boolean r5 = r4 instanceof Oh.m
            if (r5 == 0) goto Lb3
            Oh.m r4 = (Oh.m) r4
            Lh.c$b r0 = new Lh.c$b
            r0.<init>(r1, r3, r2)
            r4.a(r8, r0)
            goto Lbf
        Lb3:
            if (r0 >= r8) goto Lbf
            zh.l$b r5 = r4.b()
            r1.h1(r0, r3, r2, r5)
            int r0 = r0 + 1
            goto Lb3
        Lbf:
            Lh.a r8 = r1.f11792b
            boolean r0 = r8.g1(r2)
            if (r0 != 0) goto Lc8
            goto Ld4
        Lc8:
            Lh.a$a r0 = new Lh.a$a
            int r1 = r8.f11762d
            r0.<init>(r2, r1)
            Ih.j r8 = r8.f11760b
            r8.g(r0)
        Ld4:
            r9.size()
            return
        Ld8:
            r9 = 4
            r8.f14794d = r9
            O7.d r8 = new O7.d
            r8.<init>(r9)
            r1.c(r8)
            return
    }

    public final void e() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L7
            return
        L7:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r0.f37779h
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r1 != r2) goto L16
            r3.f()
            return
        L16:
            zh.l r1 = p502yh.a.a()
            Xh.c r0 = r0.f37786p
            Kh.p r0 = r0.i(r1)
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r0 = r0.j(r3, r1)
            r3.f14791a = r0
            return
    }

    public final void f() {
            r10 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            Xh.b r1 = r10.f14795e
            r2 = 0
            if (r0 != 0) goto L14
            r10.f14794d = r2
            O7.d r10 = new O7.d
            r10.<init>(r2)
            r1.c(r10)
            return
        L14:
            r3 = 1
            r10.f14794d = r3
            O7.d r4 = new O7.d
            r4.<init>(r3)
            r1.c(r4)
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            N6.g$c r3 = N6.g.c.MediaTypeMusicVideo
            r1.c(r3)
            N6.g$c r4 = N6.g.c.MediaTypeMovie
            r1.b(r4)
            N6.g$c r5 = N6.g.c.MediaTypeTVShow
            r1.b(r5)
            r1.f13181f = r2
            N6.g$a r6 = N6.g.a.Downloaded
            r1.f13178c = r6
            N6.f r7 = new N6.f
            r7.<init>(r1)
            r1 = r0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r7 = r1.g(r7)
            N6.a$b r8 = new N6.a$b
            r8.<init>()
            N6.a$a r9 = N6.a.EnumC0127a.COMPILATION
            r8.b(r9)
            r8.f13138o = r6
            r8.f13181f = r2
            r8.c(r4)
            r8.c(r3)
            r8.c(r5)
            N6.g r3 = r8.a()
            zh.m r3 = r1.v(r3)
            N6.b$a r4 = new N6.b$a
            r4.<init>()
            r4.f13145n = r2
            r4.f13181f = r2
            r4.f13178c = r6
            N6.b r2 = new N6.b
            r2.<init>(r4)
            zh.m r2 = r1.h(r2)
            N6.i$a r4 = new N6.i$a
            r4.<init>()
            r4.f13178c = r6
            N6.g r4 = r4.a()
            zh.m r1 = r1.R(r4)
            J4.I0 r4 = new J4.I0
            r4.<init>(r10)
            zh.m r1 = p522zh.m.n(r3, r2, r1, r7, r4)
            J4.X3 r2 = new J4.X3
            r2.<init>(r10, r0)
            Mh.i r0 = r1.f(r2)
            Oh.f r1 = Wh.a.f25062c
            Mh.o r0 = r0.l(r1)
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            O7.g$a r1 = new O7.g$a
            r1.<init>(r10)
            r0.b(r1)
            return
    }

    public final void g() {
            r4 = this;
            Hh.i r0 = r4.f14791a
            if (r0 == 0) goto L12
            boolean r0 = r0.e()
            if (r0 != 0) goto L12
            Hh.i r0 = r4.f14791a
            r0.getClass()
            Eh.b.a(r0)
        L12:
            Ah.b r0 = r4.f14792b
            if (r0 == 0) goto L21
            boolean r0 = r0.e()
            if (r0 != 0) goto L21
            Ah.b r0 = r4.f14792b
            r0.dispose()
        L21:
            O7.e[] r0 = r4.f14793c
            r1 = 0
            if (r0 == 0) goto L3a
            r0 = r1
        L27:
            O7.e[] r2 = r4.f14793c
            int r3 = r2.length
            if (r0 >= r3) goto L3a
            r2 = r2[r0]
            if (r2 == 0) goto L37
            zk.c r2 = r2.f14786a
            if (r2 == 0) goto L37
            r2.cancel()
        L37:
            int r0 = r0 + 1
            goto L27
        L3a:
            r4.f14794d = r1
            Xh.b r4 = r4.f14795e
            O7.d r0 = new O7.d
            r0.<init>(r1)
            r4.c(r0)
            return
    }
}
