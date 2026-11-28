package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Lx0/W;", "T", "Lo1/Y;", "Lx0/X;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class W<T> extends p291o1.Y<p466x0.X<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p466x0.C6752v<T> f82564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.p<O1.l, O1.a, kotlin.Pair<p466x0.V<T>, T>> f82565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.D0 f82566c;

    public W(p466x0.C6752v<T> r1, p308oi.p<? super O1.l, ? super O1.a, ? extends kotlin.Pair<? extends p466x0.V<T>, ? extends T>> r2, O.D0 r3) {
            r0 = this;
            r0.<init>()
            r0.f82564a = r1
            r0.f82565b = r2
            r0.f82566c = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            x0.X r0 = new x0.X
            r0.<init>()
            x0.v<T> r1 = r2.f82564a
            r0.f82567L = r1
            oi.p<O1.l, O1.a, kotlin.Pair<x0.V<T>, T>> r1 = r2.f82565b
            r0.f82568M = r1
            O.D0 r2 = r2.f82566c
            r0.f82569Q = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            x0.X r2 = (p466x0.X) r2
            x0.v<T> r0 = r1.f82564a
            r2.f82567L = r0
            oi.p<O1.l, O1.a, kotlin.Pair<x0.V<T>, T>> r0 = r1.f82565b
            r2.f82568M = r0
            O.D0 r1 = r1.f82566c
            r2.f82569Q = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p466x0.W
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x0.W r5 = (p466x0.W) r5
            x0.v<T> r1 = r5.f82564a
            x0.v<T> r3 = r4.f82564a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            oi.p<O1.l, O1.a, kotlin.Pair<x0.V<T>, T>> r1 = r4.f82565b
            oi.p<O1.l, O1.a, kotlin.Pair<x0.V<T>, T>> r3 = r5.f82565b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            O.D0 r4 = r4.f82566c
            O.D0 r5 = r5.f82566c
            if (r4 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            x0.v<T> r0 = r2.f82564a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.p<O1.l, O1.a, kotlin.Pair<x0.V<T>, T>> r1 = r2.f82565b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            O.D0 r2 = r2.f82566c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }
}
