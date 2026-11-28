package T0;

/* JADX INFO: renamed from: T0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LT0/d;", "Lo1/Y;", "LT0/f;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2336d extends p291o1.Y<T0.C2338f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<T0.G, kotlin.Unit> f20714a;

    public C2336d(p308oi.l<? super T0.G, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f20714a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            T0.f r0 = new T0.f
            r0.<init>()
            oi.l<T0.G, kotlin.Unit> r1 = r1.f20714a
            r0.f20715L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            T0.f r1 = (T0.C2338f) r1
            oi.l<T0.G, kotlin.Unit> r0 = r0.f20714a
            r1.f20715L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof T0.C2336d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            T0.d r4 = (T0.C2336d) r4
            oi.l<T0.G, kotlin.Unit> r4 = r4.f20714a
            oi.l<T0.G, kotlin.Unit> r3 = r3.f20714a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<T0.G, kotlin.Unit> r0 = r0.f20714a
            int r0 = r0.hashCode()
            return r0
    }
}
