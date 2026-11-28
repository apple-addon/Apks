package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/r1;", "Lo1/Y;", "LS/s1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r1 extends p291o1.Y<S.s1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.b f18842a;

    public r1() {
            r1 = this;
            O0.e$b r0 = O0.c.a.f14349k
            r1.<init>()
            r1.f18842a = r0
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.s1 r0 = new S.s1
            r0.<init>()
            O0.e$b r1 = r1.f18842a
            r0.f18851L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S.s1 r1 = (S.s1) r1
            O0.e$b r0 = r0.f18842a
            r1.f18851L = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof S.r1
            if (r0 == 0) goto Lb
            S.r1 r2 = (S.r1) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L10
            r1 = 0
            return r1
        L10:
            O0.e$b r1 = r1.f18842a
            O0.e$b r2 = r2.f18842a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            O0.e$b r0 = r0.f18842a
            float r0 = r0.f14358a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }
}
