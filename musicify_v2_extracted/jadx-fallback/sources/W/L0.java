package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/L0;", "Lo1/Y;", "LW/M0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class L0 extends p291o1.Y<W.M0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.C2640f0 f24424a;

    public L0(W.C2640f0 r1) {
            r0 = this;
            r0.<init>()
            r0.f24424a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            W.M0 r0 = new W.M0
            W.f0 r1 = r1.f24424a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            W.M0 r1 = (W.M0) r1
            W.f0 r0 = r0.f24424a
            r1.f24427L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof W.L0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            W.L0 r4 = (W.L0) r4
            W.f0 r3 = r3.f24424a
            W.f0 r4 = r4.f24424a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            W.f0 r0 = r0.f24424a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TraversablePrefetchStateModifierElement(prefetchState="
            r0.<init>(r1)
            W.f0 r2 = r2.f24424a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
