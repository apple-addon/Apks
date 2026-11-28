package p192j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lj0/a;", "Lo1/Y;", "Lj0/c;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a extends p291o1.Y<p192j0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f59968a;

    public a(p308oi.a<kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f59968a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            j0.c r0 = new j0.c
            oi.a<kotlin.Unit> r1 = r1.f59968a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            j0.c r1 = (p192j0.c) r1
            oi.a<kotlin.Unit> r0 = r0.f59968a
            r1.f59970Q = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p192j0.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            j0.a r4 = (p192j0.a) r4
            oi.a<kotlin.Unit> r4 = r4.f59968a
            oi.a<kotlin.Unit> r3 = r3.f59968a
            if (r3 != r4) goto L13
            return r0
        L13:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            oi.a<kotlin.Unit> r0 = r0.f59968a
            int r0 = r0.hashCode()
            return r0
    }
}
