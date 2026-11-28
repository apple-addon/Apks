package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/t1;", "Lo1/Y;", "LK/m1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 extends p291o1.Y<K.m1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K.p1 f9804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9805b;

    public t1(K.p1 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f9804a = r1
            r0.f9805b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            K.m1 r0 = new K.m1
            r0.<init>()
            K.p1 r1 = r2.f9804a
            r0.f9745L = r1
            boolean r2 = r2.f9805b
            r0.f9746M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            K.m1 r2 = (K.m1) r2
            K.p1 r0 = r1.f9804a
            r2.f9745L = r0
            boolean r1 = r1.f9805b
            r2.f9746M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof K.t1
            if (r0 != 0) goto L5
            goto L19
        L5:
            K.t1 r3 = (K.t1) r3
            K.p1 r0 = r3.f9804a
            K.p1 r1 = r2.f9804a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L19
            boolean r2 = r2.f9805b
            boolean r3 = r3.f9805b
            if (r2 != r3) goto L19
            r2 = 1
            return r2
        L19:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            K.p1 r0 = r3.f9804a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f9805b
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
