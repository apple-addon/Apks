package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/C;", "Lo1/Y;", "Lm1/E;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C extends p291o1.Y<p252m1.E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f64825a;

    public C(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f64825a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            m1.E r0 = new m1.E
            r0.<init>()
            java.lang.Object r1 = r1.f64825a
            r0.f64826L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            m1.E r1 = (p252m1.E) r1
            java.lang.Object r0 = r0.f64825a
            r1.f64826L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p252m1.C
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m1.C r4 = (p252m1.C) r4
            java.lang.Object r3 = r3.f64825a
            java.lang.Object r4 = r4.f64825a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f64825a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LayoutIdElement(layoutId="
            r0.<init>(r1)
            java.lang.Object r2 = r2.f64825a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
