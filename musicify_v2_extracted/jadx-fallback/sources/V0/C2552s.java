package V0;

/* JADX INFO: renamed from: V0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LV0/s;", "Lo1/Y;", "LV0/t;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2552s extends p291o1.Y<V0.C2553t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<V0.M, kotlin.Unit> f23296a;

    public C2552s(p308oi.l<? super V0.M, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f23296a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            V0.t r0 = new V0.t
            oi.l<V0.M, kotlin.Unit> r1 = r1.f23296a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            V0.t r2 = (V0.C2553t) r2
            oi.l<V0.M, kotlin.Unit> r1 = r1.f23296a
            r2.f23297L = r1
            O0.i$c r0 = r2.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            goto L1a
        Ld:
            r0 = 2
            o1.d0 r2 = p291o1.C5571k.e(r2, r0)
            o1.d0 r2 = r2.f66711U
            if (r2 == 0) goto L1a
            r0 = 1
            r2.g2(r1, r0)
        L1a:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof V0.C2552s
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            V0.s r4 = (V0.C2552s) r4
            oi.l<V0.M, kotlin.Unit> r4 = r4.f23296a
            oi.l<V0.M, kotlin.Unit> r3 = r3.f23296a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<V0.M, kotlin.Unit> r0 = r0.f23296a
            int r0 = r0.hashCode()
            return r0
    }
}
