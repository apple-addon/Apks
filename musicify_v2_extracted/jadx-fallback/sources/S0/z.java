package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/z;", "Lo1/Y;", "LS0/A;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z extends p291o1.Y<S0.A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V0.f0 f18966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p004a1.j f18967b;

    public z(V0.f0 r1, p004a1.j r2) {
            r0 = this;
            r0.<init>()
            r0.f18966a = r1
            r0.f18967b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S0.A r0 = new S0.A
            r0.<init>()
            V0.f0 r1 = r2.f18966a
            r0.f18905L = r1
            a1.j r2 = r2.f18967b
            r0.f18906M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            S0.A r3 = (S0.A) r3
            V0.f0 r0 = r3.f18905L
            V0.f0 r1 = r2.f18966a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            a1.j r2 = r2.f18967b
            if (r0 == 0) goto L16
            a1.j r0 = r3.f18906M
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L19
        L16:
            r0 = 0
            r3.f18907Q = r0
        L19:
            r3.f18905L = r1
            r3.f18906M = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S0.z
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S0.z r5 = (S0.z) r5
            V0.f0 r1 = r5.f18966a
            V0.f0 r3 = r4.f18966a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            a1.j r4 = r4.f18967b
            a1.j r5 = r5.f18967b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            V0.f0 r0 = r1.f18966a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            a1.j r1 = r1.f18967b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SimpleInnerShadowElement(shape="
            r0.<init>(r1)
            V0.f0 r1 = r2.f18966a
            r0.append(r1)
            java.lang.String r1 = ", shadow="
            r0.append(r1)
            a1.j r2 = r2.f18967b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
