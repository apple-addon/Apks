package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh0/b;", "Lo1/Y;", "Lh0/c;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b extends p291o1.Y<p153h0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.p<p068d0.a, android.content.Context, kotlin.Unit> f58976a;

    public b(p308oi.p<? super p068d0.a, ? super android.content.Context, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f58976a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            h0.c r0 = new h0.c
            r0.<init>()
            oi.p<d0.a, android.content.Context, kotlin.Unit> r3 = r3.f58976a
            r0.f58977Q = r3
            h0.a r3 = new h0.a
            Ck.W r1 = new Ck.W
            r2 = 5
            r1.<init>(r0, r2)
            r3.<init>()
            r3.f58975L = r1
            r0.r2(r3)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            h0.c r1 = (p153h0.c) r1
            oi.p<d0.a, android.content.Context, kotlin.Unit> r0 = r0.f58976a
            r1.f58977Q = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p153h0.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            h0.b r4 = (p153h0.b) r4
            oi.p<d0.a, android.content.Context, kotlin.Unit> r4 = r4.f58976a
            oi.p<d0.a, android.content.Context, kotlin.Unit> r3 = r3.f58976a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.p<d0.a, android.content.Context, kotlin.Unit> r0 = r0.f58976a
            int r0 = r0.hashCode()
            return r0
    }
}
