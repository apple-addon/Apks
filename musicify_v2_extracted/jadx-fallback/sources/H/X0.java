package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LH/X0;", "Lo1/Y;", "LH/Y0;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class X0 extends p291o1.Y<H.Y0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.E<O1.l> f5710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.e f5711b;

    public X0(I.E r2) {
            r1 = this;
            O0.e r0 = O0.c.a.f14339a
            r1.<init>()
            r1.f5710a = r2
            r1.f5711b = r0
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            H.Y0 r0 = new H.Y0
            I.E<O1.l> r1 = r2.f5710a
            O0.e r2 = r2.f5711b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            H.Y0 r2 = (H.Y0) r2
            I.E<O1.l> r0 = r1.f5710a
            r2.f5713L = r0
            O0.e r1 = r1.f5711b
            r2.f5714M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof H.X0
            if (r0 == 0) goto L1c
            H.X0 r3 = (H.X0) r3
            I.E<O1.l> r0 = r3.f5710a
            I.E<O1.l> r1 = r2.f5710a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1c
            O0.e r3 = r3.f5711b
            O0.e r2 = r2.f5711b
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            I.E<O1.l> r0 = r1.f5710a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            O0.e r1 = r1.f5711b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            return r1
    }
}
