package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/D1;", "Lo1/Y;", "LS/d1$a;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class D1 extends p291o1.Y<S.AbstractC2056d1.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.C5461o f18562a;

    public D1(p252m1.C5461o r1) {
            r0 = this;
            r0.<init>()
            r0.f18562a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.d1$a r0 = new S.d1$a
            r0.<init>()
            m1.o r1 = r1.f18562a
            r0.f18730L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S.d1$a r1 = (S.AbstractC2056d1.a) r1
            m1.o r0 = r0.f18562a
            r1.f18730L = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof S.D1
            if (r0 == 0) goto Lb
            S.D1 r2 = (S.D1) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L10
            r1 = 0
            return r1
        L10:
            m1.o r1 = r1.f18562a
            m1.o r2 = r2.f18562a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            m1.o r0 = r0.f18562a
            int r0 = r0.hashCode()
            return r0
    }
}
