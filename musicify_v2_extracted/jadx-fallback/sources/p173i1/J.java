package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Li1/J;", "Lo1/Y;", "Li1/K;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class J extends p291o1.Y<p173i1.K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p173i1.C5045b f59437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p291o1.C5582q f59438b;

    public J(p291o1.C5582q r2) {
            r1 = this;
            i1.b r0 = p024b0.W1.f34427a
            r1.<init>()
            r1.f59437a = r0
            r1.f59438b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            i1.K r0 = new i1.K
            o1.q r1 = r2.f59438b
            i1.b r2 = r2.f59437a
            r0.<init>(r2, r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            i1.K r3 = (p173i1.K) r3
            i1.b r0 = r3.f59494M
            i1.b r1 = r2.f59437a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L15
            r3.f59494M = r1
            boolean r0 = r3.f59495Q
            if (r0 == 0) goto L15
            r3.t2()
        L15:
            o1.q r2 = r2.f59438b
            r3.f59493L = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p173i1.J
            if (r0 != 0) goto L8
            goto L1f
        L8:
            i1.J r3 = (p173i1.J) r3
            i1.b r0 = r3.f59437a
            i1.b r1 = r2.f59437a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            o1.q r2 = r2.f59438b
            o1.q r3 = r3.f59438b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            i1.b r0 = r3.f59437a
            int r0 = r0.f59477b
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            int r0 = F9.j.b(r0, r1, r2)
            o1.q r3 = r3.f59438b
            if (r3 != 0) goto L11
            goto L15
        L11:
            int r2 = r3.hashCode()
        L15:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StylusHoverIconModifierElement(icon="
            r0.<init>(r1)
            i1.b r1 = r2.f59437a
            r0.append(r1)
            java.lang.String r1 = ", overrideDescendants=false, touchBoundsExpansion="
            r0.append(r1)
            o1.q r2 = r2.f59438b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
