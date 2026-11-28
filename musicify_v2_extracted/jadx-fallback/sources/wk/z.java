package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements java.lang.Comparable<wk.z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f82455b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.C6719i f82456a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static wk.z a(java.lang.String r1) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                wk.i r0 = xk.c.f84141a
                wk.f r0 = new wk.f
                r0.<init>()
                r0.M0(r1)
                r1 = 0
                wk.z r1 = xk.c.d(r0, r1)
                return r1
        }

        public static wk.z b(java.io.File r1) {
                java.lang.String r0 = wk.z.f82455b
                java.lang.String r1 = r1.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                wk.z r1 = a(r1)
                return r1
        }
    }

    static {
            java.lang.String r0 = java.io.File.separator
            java.lang.String r1 = "separator"
            kotlin.jvm.internal.l.f(r0, r1)
            wk.z.f82455b = r0
            return
    }

    public z(wk.C6719i r2) {
            r1 = this;
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82456a = r2
            return
    }

    public final java.util.ArrayList a() {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = xk.c.a(r7)
            r2 = -1
            r3 = 92
            wk.i r7 = r7.f82456a
            if (r1 != r2) goto L12
            r1 = 0
            goto L20
        L12:
            int r2 = r7.n()
            if (r1 >= r2) goto L20
            byte r2 = r7.s(r1)
            if (r2 != r3) goto L20
            int r1 = r1 + 1
        L20:
            int r2 = r7.n()
            r4 = r1
        L25:
            if (r1 >= r2) goto L41
            byte r5 = r7.s(r1)
            r6 = 47
            if (r5 == r6) goto L35
            byte r5 = r7.s(r1)
            if (r5 != r3) goto L3e
        L35:
            wk.i r4 = r7.x(r4, r1)
            r0.add(r4)
            int r4 = r1 + 1
        L3e:
            int r1 = r1 + 1
            goto L25
        L41:
            int r1 = r7.n()
            if (r4 >= r1) goto L52
            int r1 = r7.n()
            wk.i r7 = r7.x(r4, r1)
            r0.add(r7)
        L52:
            return r0
    }

    @Override // java.lang.Comparable
    public final int compareTo(wk.z r2) {
            r1 = this;
            wk.z r2 = (wk.z) r2
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.i r1 = r1.f82456a
            wk.i r2 = r2.f82456a
            int r1 = r1.e(r2)
            return r1
    }

    public final wk.z e() {
            r10 = this;
            wk.i r0 = xk.c.f84144d
            wk.i r1 = r10.f82456a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r0)
            if (r2 != 0) goto Lc7
            wk.i r2 = xk.c.f84141a
            boolean r3 = kotlin.jvm.internal.l.c(r1, r2)
            if (r3 != 0) goto Lc7
            wk.i r3 = xk.c.f84142b
            boolean r4 = kotlin.jvm.internal.l.c(r1, r3)
            if (r4 != 0) goto Lc7
            wk.i r4 = xk.c.f84145e
            r1.getClass()
            java.lang.String r5 = "suffix"
            kotlin.jvm.internal.l.g(r4, r5)
            int r5 = r1.n()
            byte[] r6 = r4.f82417a
            int r7 = r6.length
            int r5 = r5 - r7
            int r6 = r6.length
            boolean r4 = r1.w(r5, r4, r6)
            r5 = 3
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L58
            int r4 = r1.n()
            if (r4 != r6) goto L3e
            goto Lc7
        L3e:
            int r4 = r1.n()
            int r4 = r4 - r5
            boolean r4 = r1.w(r4, r2, r7)
            if (r4 == 0) goto L4b
            goto Lc7
        L4b:
            int r4 = r1.n()
            int r4 = r4 - r5
            boolean r4 = r1.w(r4, r3, r7)
            if (r4 == 0) goto L58
            goto Lc7
        L58:
            int r2 = wk.C6719i.u(r1, r2)
            r4 = -1
            if (r2 == r4) goto L60
            goto L64
        L60:
            int r2 = wk.C6719i.u(r1, r3)
        L64:
            r8 = 0
            if (r2 != r6) goto L7e
            java.lang.Character r9 = r10.q()
            if (r9 == 0) goto L7e
            int r10 = r1.n()
            if (r10 != r5) goto L74
            goto Lc7
        L74:
            wk.z r10 = new wk.z
            wk.i r0 = wk.C6719i.y(r1, r8, r5, r7)
            r10.<init>(r0)
            return r10
        L7e:
            if (r2 != r7) goto L90
            java.lang.String r5 = "prefix"
            kotlin.jvm.internal.l.g(r3, r5)
            int r5 = r3.n()
            boolean r3 = r1.w(r8, r3, r5)
            if (r3 == 0) goto L90
            goto Lc7
        L90:
            if (r2 != r4) goto La9
            java.lang.Character r10 = r10.q()
            if (r10 == 0) goto La9
            int r10 = r1.n()
            if (r10 != r6) goto L9f
            goto Lc7
        L9f:
            wk.z r10 = new wk.z
            wk.i r0 = wk.C6719i.y(r1, r8, r6, r7)
            r10.<init>(r0)
            return r10
        La9:
            if (r2 != r4) goto Lb1
            wk.z r10 = new wk.z
            r10.<init>(r0)
            return r10
        Lb1:
            if (r2 != 0) goto Lbd
            wk.z r10 = new wk.z
            wk.i r0 = wk.C6719i.y(r1, r8, r7, r7)
            r10.<init>(r0)
            return r10
        Lbd:
            wk.z r10 = new wk.z
            wk.i r0 = wk.C6719i.y(r1, r8, r2, r7)
            r10.<init>(r0)
            return r10
        Lc7:
            r10 = 0
            return r10
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof wk.z
            if (r0 == 0) goto L12
            wk.z r2 = (wk.z) r2
            wk.i r2 = r2.f82456a
            wk.i r1 = r1.f82456a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final wk.z g(wk.z r12) {
            r11 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r12, r0)
            int r0 = xk.c.a(r11)
            wk.i r1 = r11.f82456a
            r2 = 0
            r3 = 0
            r4 = -1
            if (r0 != r4) goto L12
            r5 = r2
            goto L1b
        L12:
            wk.z r5 = new wk.z
            wk.i r0 = r1.x(r3, r0)
            r5.<init>(r0)
        L1b:
            int r0 = xk.c.a(r12)
            wk.i r6 = r12.f82456a
            if (r0 != r4) goto L24
            goto L2d
        L24:
            wk.z r2 = new wk.z
            wk.i r0 = r6.x(r3, r0)
            r2.<init>(r0)
        L2d:
            boolean r0 = kotlin.jvm.internal.l.c(r5, r2)
            java.lang.String r2 = " and "
            if (r0 == 0) goto Le1
            java.util.ArrayList r0 = r11.a()
            java.util.ArrayList r5 = r12.a()
            int r7 = r0.size()
            int r8 = r5.size()
            int r7 = java.lang.Math.min(r7, r8)
            r8 = r3
        L4a:
            if (r8 >= r7) goto L5d
            java.lang.Object r9 = r0.get(r8)
            java.lang.Object r10 = r5.get(r8)
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L5d
            int r8 = r8 + 1
            goto L4a
        L5d:
            if (r8 != r7) goto L70
            int r1 = r1.n()
            int r6 = r6.n()
            if (r1 != r6) goto L70
            java.lang.String r11 = "."
            wk.z r11 = wk.z.a.a(r11)
            return r11
        L70:
            int r1 = r5.size()
            java.util.List r1 = r5.subList(r8, r1)
            wk.i r6 = xk.c.f84145e
            int r1 = r1.indexOf(r6)
            if (r1 != r4) goto Lc3
            wk.f r1 = new wk.f
            r1.<init>()
            wk.i r12 = xk.c.c(r12)
            if (r12 != 0) goto L97
            wk.i r12 = xk.c.c(r11)
            if (r12 != 0) goto L97
            java.lang.String r11 = wk.z.f82455b
            wk.i r12 = xk.c.f(r11)
        L97:
            int r11 = r5.size()
            r2 = r8
        L9c:
            if (r2 >= r11) goto La9
            wk.i r4 = xk.c.f84145e
            r1.e0(r4)
            r1.e0(r12)
            int r2 = r2 + 1
            goto L9c
        La9:
            int r11 = r0.size()
        Lad:
            if (r8 >= r11) goto Lbe
            java.lang.Object r2 = r0.get(r8)
            wk.i r2 = (wk.C6719i) r2
            r1.e0(r2)
            r1.e0(r12)
            int r8 = r8 + 1
            goto Lad
        Lbe:
            wk.z r11 = xk.c.d(r1, r3)
            return r11
        Lc3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Impossible relative path to resolve: "
            r0.<init>(r1)
            r0.append(r11)
            r0.append(r2)
            r0.append(r12)
            java.lang.String r11 = r0.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        Le1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Paths of different roots cannot be relative to each other: "
            r0.<init>(r1)
            r0.append(r11)
            r0.append(r2)
            r0.append(r12)
            java.lang.String r11 = r0.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
    }

    public final int hashCode() {
            r0 = this;
            wk.i r0 = r0.f82456a
            int r0 = r0.hashCode()
            return r0
    }

    public final wk.z n(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.f r0 = new wk.f
            r0.<init>()
            r0.M0(r2)
            r2 = 0
            wk.z r0 = xk.c.d(r0, r2)
            wk.z r1 = xk.c.b(r1, r0, r2)
            return r1
    }

    public final java.io.File o() {
            r1 = this;
            java.io.File r0 = new java.io.File
            wk.i r1 = r1.f82456a
            java.lang.String r1 = r1.A()
            r0.<init>(r1)
            return r0
    }

    public final java.nio.file.Path p() {
            r1 = this;
            wk.i r1 = r1.f82456a
            java.lang.String r1 = r1.A()
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.nio.file.Path r1 = java.nio.file.Paths.get(r1, r0)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.Character q() {
            r2 = this;
            wk.i r0 = xk.c.f84141a
            wk.i r2 = r2.f82456a
            int r0 = wk.C6719i.q(r2, r0)
            r1 = -1
            if (r0 == r1) goto Lc
            goto L3a
        Lc:
            int r0 = r2.n()
            r1 = 2
            if (r0 >= r1) goto L14
            goto L3a
        L14:
            r0 = 1
            byte r0 = r2.s(r0)
            r1 = 58
            if (r0 == r1) goto L1e
            goto L3a
        L1e:
            r0 = 0
            byte r2 = r2.s(r0)
            char r2 = (char) r2
            r0 = 97
            if (r0 > r2) goto L2d
            r0 = 123(0x7b, float:1.72E-43)
            if (r2 >= r0) goto L2d
            goto L35
        L2d:
            r0 = 65
            if (r0 > r2) goto L3a
            r0 = 91
            if (r2 >= r0) goto L3a
        L35:
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            return r2
        L3a:
            r2 = 0
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            wk.i r0 = r0.f82456a
            java.lang.String r0 = r0.A()
            return r0
    }
}
