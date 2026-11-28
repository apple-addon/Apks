package p133g1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lg1/d;", "Lo1/Y;", "Lg1/g;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d extends p291o1.Y<p133g1.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p133g1.b, java.lang.Boolean> f58487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p133g1.b, java.lang.Boolean> f58488b;

    public d(p308oi.l<? super p133g1.b, java.lang.Boolean> r1, p308oi.l<? super p133g1.b, java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.f58487a = r1
            r0.f58488b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            g1.g r0 = new g1.g
            r0.<init>()
            oi.l<g1.b, java.lang.Boolean> r1 = r2.f58487a
            r0.f58489L = r1
            oi.l<g1.b, java.lang.Boolean> r2 = r2.f58488b
            r0.f58490M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            g1.g r2 = (p133g1.g) r2
            oi.l<g1.b, java.lang.Boolean> r0 = r1.f58487a
            r2.f58489L = r0
            oi.l<g1.b, java.lang.Boolean> r1 = r1.f58488b
            r2.f58490M = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p133g1.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            g1.d r5 = (p133g1.d) r5
            oi.l<g1.b, java.lang.Boolean> r1 = r5.f58487a
            oi.l<g1.b, java.lang.Boolean> r3 = r4.f58487a
            if (r3 == r1) goto L13
            return r2
        L13:
            oi.l<g1.b, java.lang.Boolean> r4 = r4.f58488b
            oi.l<g1.b, java.lang.Boolean> r5 = r5.f58488b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            oi.l<g1.b, java.lang.Boolean> r1 = r2.f58487a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            oi.l<g1.b, java.lang.Boolean> r2 = r2.f58488b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }
}
