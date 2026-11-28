package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends O4.G implements java.lang.Iterable<O4.G>, p328pi.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f14643h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final R4.q f14644g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static O4.G a(O4.H r2) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                I.a1 r0 = new I.a1
                r1 = 1
                r0.<init>(r1)
                Fj.i r2 = Fj.p.x(r0, r2)
                java.lang.Object r2 = Fj.t.G(r2)
                O4.G r2 = (O4.G) r2
                return r2
        }
    }

    public H(O4.I r1) {
            r0 = this;
            r0.<init>(r1)
            R4.q r1 = new R4.q
            r1.<init>(r0)
            r0.f14644g = r1
            return
    }

    public final O4.G.b A(Ei.S r3, O4.G r4) {
            r2 = this;
            java.lang.String r0 = "lastVisited"
            kotlin.jvm.internal.l.g(r4, r0)
            O4.G$b r0 = super.q(r3)
            R4.q r2 = r2.f14644g
            r1 = 1
            O4.G$b r2 = r2.c(r0, r3, r1, r4)
            return r2
    }

    @Override // O4.G
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L3
            goto L5d
        L3:
            if (r4 == 0) goto L5f
            boolean r0 = r4 instanceof O4.H
            if (r0 != 0) goto La
            goto L5f
        La:
            boolean r0 = super.equals(r4)
            if (r0 == 0) goto L5f
            R4.q r3 = r3.f14644g
            F.c0<O4.G> r0 = r3.f16925b
            int r0 = r0.h()
            O4.H r4 = (O4.H) r4
            R4.q r4 = r4.f14644g
            F.c0<O4.G> r1 = r4.f16925b
            int r1 = r1.h()
            if (r0 != r1) goto L5f
            int r0 = r3.f16926c
            int r1 = r4.f16926c
            if (r0 != r1) goto L5f
            java.lang.String r0 = "<this>"
            F.c0<O4.G> r3 = r3.f16925b
            kotlin.jvm.internal.l.g(r3, r0)
            F.f0 r0 = new F.f0
            r0.<init>(r3)
            Fj.i r3 = Fj.p.t(r0)
            Fj.a r3 = (Fj.a) r3
            java.util.Iterator r3 = r3.iterator()
        L40:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r3.next()
            O4.G r0 = (O4.G) r0
            R4.o r1 = r0.f14633b
            int r1 = r1.f16919e
            F.c0<O4.G> r2 = r4.f16925b
            java.lang.Object r1 = r2.e(r1)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L5f
        L5d:
            r3 = 1
            return r3
        L5f:
            r3 = 0
            return r3
    }

    @Override // O4.G
    public final int hashCode() {
            r7 = this;
            R4.q r7 = r7.f14644g
            int r0 = r7.f16926c
            F.c0<O4.G> r7 = r7.f16925b
            int r1 = r7.h()
            r2 = 0
        Lb:
            if (r2 >= r1) goto L27
            int r3 = r7.f(r2)
            java.lang.Object r4 = r7.i(r2)
            O4.G r4 = (O4.G) r4
            r5 = 31
            r6 = 31
            int r0 = H4.b.a(r0, r5, r3, r6)
            int r3 = r4.hashCode()
            int r0 = r0 + r3
            int r2 = r2 + 1
            goto Lb
        L27:
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<O4.G> iterator() {
            r1 = this;
            R4.q r1 = r1.f14644g
            r1.getClass()
            R4.p r0 = new R4.p
            r0.<init>(r1)
            return r0
    }

    @Override // O4.G
    public final O4.G.b q(Ei.S r4) {
            r3 = this;
            O4.G$b r0 = super.q(r4)
            R4.q r3 = r3.f14644g
            r3.getClass()
            O4.H r1 = r3.f16924a
            r2 = 0
            O4.G$b r3 = r3.c(r0, r4, r2, r1)
            return r3
    }

    @Override // O4.G
    public final void s(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            super.s(r3, r4)
            android.content.res.Resources r0 = r3.getResources()
            int[] r1 = P4.a.f15298d
            android.content.res.TypedArray r4 = r0.obtainAttributes(r4, r1)
            java.lang.String r0 = "obtainAttributes(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r0 = 0
            int r0 = r4.getResourceId(r0, r0)
            R4.q r2 = r2.f14644g
            r2.d(r0)
            int r0 = r2.f16926c
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            if (r0 > r1) goto L28
            java.lang.String r3 = java.lang.String.valueOf(r0)
            goto L38
        L28:
            android.content.res.Resources r3 = r3.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L34
            java.lang.String r3 = r3.getResourceName(r0)     // Catch: android.content.res.Resources.NotFoundException -> L34
            kotlin.jvm.internal.l.d(r3)     // Catch: android.content.res.Resources.NotFoundException -> L34
            goto L38
        L34:
            java.lang.String r3 = java.lang.String.valueOf(r0)
        L38:
            r2.f16927d = r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r4.recycle()
            return
    }

    @Override // O4.G
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            R4.q r1 = r3.f14644g
            r1.getClass()
            r1.getClass()
            int r2 = r1.f16926c
            O4.G r3 = r3.y(r2)
            java.lang.String r2 = " startDestination="
            r0.append(r2)
            if (r3 != 0) goto L41
            java.lang.String r3 = r1.f16927d
            if (r3 == 0) goto L29
            r0.append(r3)
            goto L52
        L29:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = "0x"
            r3.<init>(r2)
            int r1 = r1.f16926c
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            goto L52
        L41:
            java.lang.String r1 = "{"
            r0.append(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
        L52:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    public final void u(O4.H r3) {
            r2 = this;
            R4.q r2 = r2.f14644g
            r2.getClass()
            java.util.Iterator r3 = r3.iterator()
        L9:
            r0 = r3
            R4.p r0 = (R4.p) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            O4.G r1 = (O4.G) r1
            r0.remove()
            r2.a(r1)
            goto L9
        L1f:
            return
    }

    public final O4.G y(int r4) {
            r3 = this;
            R4.q r3 = r3.f14644g
            O4.H r0 = r3.f16924a
            r1 = 0
            r2 = 0
            O4.G r3 = r3.b(r4, r0, r2, r1)
            return r3
    }
}
