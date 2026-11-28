package K;

/* JADX INFO: renamed from: K.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/r0;", "Lo1/Y;", "LK/v0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1556r0 extends p291o1.Y<K.C1564v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9785a;

    public C1556r0(Q.k r1) {
            r0 = this;
            r0.<init>()
            r0.f9785a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            K.v0 r0 = new K.v0
            r0.<init>()
            Q.k r1 = r1.f9785a
            r0.f9816L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            K.v0 r2 = (K.C1564v0) r2
            Q.k r0 = r2.f9816L
            Q.k r1 = r1.f9785a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L11
            r2.t2()
            r2.f9816L = r1
        L11:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof K.C1556r0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K.r0 r4 = (K.C1556r0) r4
            Q.k r4 = r4.f9785a
            Q.k r3 = r3.f9785a
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            Q.k r0 = r0.f9785a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }
}
