package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends wk.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wk.z f84151e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.ClassLoader f84152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.l f84153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f84154d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final boolean a(wk.z r5) {
                wk.z r0 = xk.f.f84151e
                r5.getClass()
                wk.i r0 = xk.c.f84141a
                wk.i r1 = r5.f82456a
                int r0 = wk.C6719i.u(r1, r0)
                r2 = -1
                if (r0 == r2) goto L11
                goto L17
            L11:
                wk.i r0 = xk.c.f84142b
                int r0 = wk.C6719i.u(r1, r0)
            L17:
                r3 = 1
                r4 = 2
                if (r0 == r2) goto L22
                int r0 = r0 + r3
                r5 = 0
                wk.i r1 = wk.C6719i.y(r1, r0, r5, r4)
                goto L30
            L22:
                java.lang.Character r5 = r5.q()
                if (r5 == 0) goto L30
                int r5 = r1.n()
                if (r5 != r4) goto L30
                wk.i r1 = wk.C6719i.f82416d
            L30:
                java.lang.String r5 = r1.A()
                java.lang.String r0 = ".class"
                boolean r5 = Gj.w.x(r5, r0, r3)
                r5 = r5 ^ r3
                return r5
        }
    }

    static {
            java.lang.String r0 = wk.z.f82455b
            java.lang.String r0 = "/"
            wk.z r0 = wk.z.a.a(r0)
            xk.f.f84151e = r0
            return
    }

    public f(java.lang.ClassLoader r3) {
            r2 = this;
            java.lang.String r0 = "systemFileSystem"
            wk.t r1 = wk.l.f82434a
            kotlin.jvm.internal.l.g(r1, r0)
            r2.<init>()
            r2.f84152b = r3
            r2.f84153c = r1
            com.apple.android.music.collection.mediaapi.fragment.D0 r3 = new com.apple.android.music.collection.mediaapi.fragment.D0
            r0 = 1
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.f84154d = r3
            return
    }

    @Override // wk.l
    public final void a(wk.z r2) {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r2, r0)
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " is read-only"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            r2.<init>(r1)
            throw r2
    }

    @Override // wk.l
    public final java.util.List<wk.z> d(wk.z r12) {
            r11 = this;
            java.lang.String r0 = "dir"
            kotlin.jvm.internal.l.g(r12, r0)
            wk.z r0 = xk.f.f84151e
            r0.getClass()
            r1 = 1
            wk.z r2 = xk.c.b(r0, r12, r1)
            wk.z r2 = r2.g(r0)
            wk.i r2 = r2.f82456a
            java.lang.String r2 = r2.A()
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            ai.t r11 = r11.f84154d
            java.lang.Object r11 = r11.getValue()
            java.util.List r11 = (java.util.List) r11
            java.util.Iterator r11 = r11.iterator()
            r4 = 0
        L2b:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto Lb3
            java.lang.Object r5 = r11.next()
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r6 = r5.component1()
            wk.l r6 = (wk.l) r6
            java.lang.Object r5 = r5.component2()
            wk.z r5 = (wk.z) r5
            wk.z r7 = r5.n(r2)     // Catch: java.io.IOException -> L2b
            java.util.List r6 = r6.d(r7)     // Catch: java.io.IOException -> L2b
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.io.IOException -> L2b
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.io.IOException -> L2b
            r7.<init>()     // Catch: java.io.IOException -> L2b
            java.util.Iterator r6 = r6.iterator()     // Catch: java.io.IOException -> L2b
        L56:
            boolean r8 = r6.hasNext()     // Catch: java.io.IOException -> L2b
            if (r8 == 0) goto L6d
            java.lang.Object r8 = r6.next()     // Catch: java.io.IOException -> L2b
            r9 = r8
            wk.z r9 = (wk.z) r9     // Catch: java.io.IOException -> L2b
            boolean r9 = xk.f.a.a(r9)     // Catch: java.io.IOException -> L2b
            if (r9 == 0) goto L56
            r7.add(r8)     // Catch: java.io.IOException -> L2b
            goto L56
        L6d:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.io.IOException -> L2b
            r8 = 10
            int r8 = p042bi.p.A(r7, r8)     // Catch: java.io.IOException -> L2b
            r6.<init>(r8)     // Catch: java.io.IOException -> L2b
            java.util.Iterator r7 = r7.iterator()     // Catch: java.io.IOException -> L2b
        L7c:
            boolean r8 = r7.hasNext()     // Catch: java.io.IOException -> L2b
            if (r8 == 0) goto Lad
            java.lang.Object r8 = r7.next()     // Catch: java.io.IOException -> L2b
            wk.z r8 = (wk.z) r8     // Catch: java.io.IOException -> L2b
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.l.g(r8, r9)     // Catch: java.io.IOException -> L2b
            wk.i r9 = r5.f82456a     // Catch: java.io.IOException -> L2b
            java.lang.String r9 = r9.A()     // Catch: java.io.IOException -> L2b
            wk.i r8 = r8.f82456a     // Catch: java.io.IOException -> L2b
            java.lang.String r8 = r8.A()     // Catch: java.io.IOException -> L2b
            java.lang.String r8 = Gj.A.V(r8, r9)     // Catch: java.io.IOException -> L2b
            r9 = 47
            r10 = 92
            java.lang.String r8 = Gj.w.C(r8, r10, r9)     // Catch: java.io.IOException -> L2b
            wk.z r8 = r0.n(r8)     // Catch: java.io.IOException -> L2b
            r6.add(r8)     // Catch: java.io.IOException -> L2b
            goto L7c
        Lad:
            p042bi.s.D(r6, r3)     // Catch: java.io.IOException -> L2b
            r4 = r1
            goto L2b
        Lb3:
            if (r4 == 0) goto Lba
            java.util.List r11 = p042bi.v.M0(r3)
            return r11
        Lba:
            java.io.FileNotFoundException r11 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "file not found: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r11.<init>(r12)
            throw r11
    }

    @Override // wk.l
    public final wk.C6721k f(wk.z r3) {
            r2 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = xk.f.a.a(r3)
            if (r0 != 0) goto Lc
            goto L50
        Lc:
            wk.z r0 = xk.f.f84151e
            r0.getClass()
            r1 = 1
            wk.z r3 = xk.c.b(r0, r3, r1)
            wk.z r3 = r3.g(r0)
            wk.i r3 = r3.f82456a
            java.lang.String r3 = r3.A()
            ai.t r2 = r2.f84154d
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r2.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.component1()
            wk.l r1 = (wk.l) r1
            java.lang.Object r0 = r0.component2()
            wk.z r0 = (wk.z) r0
            wk.z r0 = r0.n(r3)
            wk.k r0 = r1.f(r0)
            if (r0 != 0) goto L4f
            goto L2c
        L4f:
            return r0
        L50:
            r2 = 0
            return r2
    }

    @Override // wk.l
    public final wk.AbstractC6720j g(wk.z r5) {
            r4 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = xk.f.a.a(r5)
            java.lang.String r1 = "file not found: "
            if (r0 == 0) goto L60
            wk.z r0 = xk.f.f84151e
            r0.getClass()
            r2 = 1
            wk.z r2 = xk.c.b(r0, r5, r2)
            wk.z r0 = r2.g(r0)
            wk.i r0 = r0.f82456a
            java.lang.String r0 = r0.A()
            ai.t r4 = r4.f84154d
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.util.Iterator r4 = r4.iterator()
        L2d:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r4.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.component1()
            wk.l r3 = (wk.l) r3
            java.lang.Object r2 = r2.component2()
            wk.z r2 = (wk.z) r2
            wk.z r2 = r2.n(r0)     // Catch: java.io.FileNotFoundException -> L2d
            wk.j r4 = r3.g(r2)     // Catch: java.io.FileNotFoundException -> L2d
            return r4
        L4e:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L60:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
    }

    @Override // wk.l
    public final wk.G h(wk.z r2) {
            r1 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r2, r0)
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " is read-only"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            r2.<init>(r1)
            throw r2
    }

    @Override // wk.l
    public final wk.I i(wk.z r4) {
            r3 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = xk.f.a.a(r4)
            java.lang.String r1 = "file not found: "
            if (r0 == 0) goto L40
            wk.z r0 = xk.f.f84151e
            r0.getClass()
            r2 = 0
            wk.z r2 = xk.c.b(r0, r4, r2)
            wk.z r0 = r2.g(r0)
            wk.i r0 = r0.f82456a
            java.lang.String r0 = r0.A()
            java.lang.ClassLoader r3 = r3.f84152b
            java.io.InputStream r3 = r3.getResourceAsStream(r0)
            if (r3 == 0) goto L2e
            wk.r r3 = wk.v.f(r3)
            return r3
        L2e:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L40:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
    }
}
