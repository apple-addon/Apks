package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/B;", "Lo1/Y;", "Lm1/N;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class B extends p291o1.Y<p252m1.N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.q<p252m1.InterfaceC5440d0, p252m1.Z, O1.a, p252m1.InterfaceC5436b0> f64819a;

    public B(p308oi.q<? super p252m1.InterfaceC5440d0, ? super p252m1.Z, ? super O1.a, ? extends p252m1.InterfaceC5436b0> r1) {
            r0 = this;
            r0.<init>()
            r0.f64819a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            m1.N r0 = new m1.N
            r0.<init>()
            oi.q<m1.d0, m1.Z, O1.a, m1.b0> r1 = r1.f64819a
            r0.f64861L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            m1.N r1 = (p252m1.N) r1
            oi.q<m1.d0, m1.Z, O1.a, m1.b0> r0 = r0.f64819a
            r1.f64861L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p252m1.B
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m1.B r4 = (p252m1.B) r4
            oi.q<m1.d0, m1.Z, O1.a, m1.b0> r4 = r4.f64819a
            oi.q<m1.d0, m1.Z, O1.a, m1.b0> r3 = r3.f64819a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.q<m1.d0, m1.Z, O1.a, m1.b0> r0 = r0.f64819a
            int r0 = r0.hashCode()
            return r0
    }
}
