package S;

/* JADX INFO: renamed from: S.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/e0;", "Lo1/Y;", "LS/f0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2058e0 extends p291o1.Y<S.C2061f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.a f18748a;

    public C2058e0(O0.e.a r1) {
            r0 = this;
            r0.<init>()
            r0.f18748a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.f0 r0 = new S.f0
            r0.<init>()
            O0.e$a r1 = r1.f18748a
            r0.f18756L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S.f0 r1 = (S.C2061f0) r1
            O0.e$a r0 = r0.f18748a
            r1.f18756L = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof S.C2058e0
            if (r0 == 0) goto Lb
            S.e0 r2 = (S.C2058e0) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L10
            r1 = 0
            return r1
        L10:
            O0.e$a r1 = r1.f18748a
            O0.e$a r2 = r2.f18748a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            O0.e$a r0 = r0.f18748a
            float r0 = r0.f14357a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }
}
