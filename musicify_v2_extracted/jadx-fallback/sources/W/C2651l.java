package W;

/* JADX INFO: renamed from: W.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/l;", "Lo1/Y;", "LW/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2651l extends p291o1.Y<W.C2656o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.InterfaceC2657p f24533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.C2649k f24534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.D0 f24535c;

    public C2651l(W.InterfaceC2657p r1, W.C2649k r2, O.D0 r3) {
            r0 = this;
            r0.<init>()
            r0.f24533a = r1
            r0.f24534b = r2
            r0.f24535c = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            W.o r0 = new W.o
            r0.<init>()
            W.p r1 = r2.f24533a
            r0.f24556L = r1
            W.k r1 = r2.f24534b
            r0.f24557M = r1
            O.D0 r2 = r2.f24535c
            r0.f24558Q = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            W.o r2 = (W.C2656o) r2
            W.p r0 = r1.f24533a
            r2.f24556L = r0
            W.k r0 = r1.f24534b
            r2.f24557M = r0
            O.D0 r1 = r1.f24535c
            r2.f24558Q = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof W.C2651l
            if (r0 != 0) goto L8
            goto L26
        L8:
            W.l r3 = (W.C2651l) r3
            W.p r0 = r3.f24533a
            W.p r1 = r2.f24533a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L26
        L15:
            W.k r0 = r2.f24534b
            W.k r1 = r3.f24534b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L26
        L20:
            O.D0 r2 = r2.f24535c
            O.D0 r3 = r3.f24535c
            if (r2 == r3) goto L28
        L26:
            r2 = 0
            return r2
        L28:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            W.p r0 = r3.f24533a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            W.k r2 = r3.f24534b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            int r0 = F9.j.b(r2, r1, r0)
            O.D0 r3 = r3.f24535c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}
