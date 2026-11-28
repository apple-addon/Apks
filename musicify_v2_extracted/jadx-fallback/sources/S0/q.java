package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/q;", "Lo1/Y;", "LS0/s;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q extends p291o1.Y<S0.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.c f18939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.c f18941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p252m1.InterfaceC5453k f18942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.C2559z f18944f;

    public q(Z0.c r1, O0.c r2, p252m1.InterfaceC5453k r3, float r4, V0.C2559z r5) {
            r0 = this;
            r0.<init>()
            r0.f18939a = r1
            r1 = 1
            r0.f18940b = r1
            r0.f18941c = r2
            r0.f18942d = r3
            r0.f18943e = r4
            r0.f18944f = r5
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S0.s r0 = new S0.s
            r0.<init>()
            Z0.c r1 = r2.f18939a
            r0.f18945L = r1
            boolean r1 = r2.f18940b
            r0.f18946M = r1
            O0.c r1 = r2.f18941c
            r0.f18947Q = r1
            m1.k r1 = r2.f18942d
            r0.f18948T = r1
            float r1 = r2.f18943e
            r0.f18949U = r1
            V0.z r2 = r2.f18944f
            r0.f18950V = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r8) {
            r7 = this;
            S0.s r8 = (S0.s) r8
            boolean r0 = r8.f18946M
            Z0.c r1 = r7.f18939a
            boolean r2 = r7.f18940b
            if (r0 != r2) goto L1f
            if (r2 == 0) goto L1d
            Z0.c r0 = r8.f18945L
            long r3 = r0.h()
            long r5 = r1.h()
            boolean r0 = U0.f.a(r3, r5)
            if (r0 != 0) goto L1d
            goto L1f
        L1d:
            r0 = 0
            goto L20
        L1f:
            r0 = 1
        L20:
            r8.f18945L = r1
            r8.f18946M = r2
            O0.c r1 = r7.f18941c
            r8.f18947Q = r1
            m1.k r1 = r7.f18942d
            r8.f18948T = r1
            float r1 = r7.f18943e
            r8.f18949U = r1
            V0.z r7 = r7.f18944f
            r8.f18950V = r7
            if (r0 == 0) goto L3d
            o1.E r7 = p291o1.C5571k.g(r8)
            r7.P()
        L3d:
            p291o1.C5583s.a(r8)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L49
        L3:
            boolean r0 = r3 instanceof S0.q
            if (r0 != 0) goto L8
            goto L47
        L8:
            S0.q r3 = (S0.q) r3
            Z0.c r0 = r3.f18939a
            Z0.c r1 = r2.f18939a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L47
        L15:
            boolean r0 = r2.f18940b
            boolean r1 = r3.f18940b
            if (r0 == r1) goto L1c
            goto L47
        L1c:
            O0.c r0 = r2.f18941c
            O0.c r1 = r3.f18941c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L27
            goto L47
        L27:
            m1.k r0 = r2.f18942d
            m1.k r1 = r3.f18942d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L32
            goto L47
        L32:
            float r0 = r2.f18943e
            float r1 = r3.f18943e
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L3d
            goto L47
        L3d:
            V0.z r2 = r2.f18944f
            V0.z r3 = r3.f18944f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L49
        L47:
            r2 = 0
            return r2
        L49:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            Z0.c r0 = r3.f18939a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f18940b
            int r0 = F9.j.b(r0, r1, r2)
            O0.c r2 = r3.f18941c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            m1.k r0 = r3.f18942d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r2 = r3.f18943e
            int r0 = F9.g.b(r2, r0, r1)
            V0.z r3 = r3.f18944f
            if (r3 != 0) goto L2b
            r3 = 0
            goto L2f
        L2b:
            int r3 = r3.hashCode()
        L2f:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PainterElement(painter="
            r0.<init>(r1)
            Z0.c r1 = r2.f18939a
            r0.append(r1)
            java.lang.String r1 = ", sizeToIntrinsics="
            r0.append(r1)
            boolean r1 = r2.f18940b
            r0.append(r1)
            java.lang.String r1 = ", alignment="
            r0.append(r1)
            O0.c r1 = r2.f18941c
            r0.append(r1)
            java.lang.String r1 = ", contentScale="
            r0.append(r1)
            m1.k r1 = r2.f18942d
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r2.f18943e
            r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            r0.append(r1)
            V0.z r2 = r2.f18944f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
