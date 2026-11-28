package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LR1/f;", "Lo1/Y;", "LR1/i;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f extends p291o1.Y<R1.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R1.b.k f16401a;

    public f(R1.b.k r1) {
            r0 = this;
            r0.<init>()
            r0.f16401a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            R1.i r0 = new R1.i
            R1.b$k r1 = r1.f16401a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            R1.i r2 = (R1.i) r2
            R1.b$k r1 = r1.f16401a
            r2.f16407L = r1
            boolean r0 = r2.f14366H
            if (r0 == 0) goto Lf
            R1.h r2 = r2.f16408M
            r1.invoke(r2)
        Lf:
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 == r2) goto L11
            boolean r0 = r2 instanceof R1.f
            if (r0 == 0) goto Lf
            R1.f r2 = (R1.f) r2
            R1.b$k r2 = r2.f16401a
            R1.b$k r1 = r1.f16401a
            if (r1 != r2) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            R1.b$k r0 = r0.f16401a
            int r0 = r0.hashCode()
            return r0
    }
}
