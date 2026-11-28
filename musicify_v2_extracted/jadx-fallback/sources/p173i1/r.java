package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Li1/r;", "Lo1/Y;", "Li1/s;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r extends p291o1.Y<p173i1.C5061s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p173i1.C5045b f59524a;

    public r(p173i1.C5045b r1) {
            r0 = this;
            r0.<init>()
            r0.f59524a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            i1.s r0 = new i1.s
            i1.b r1 = r1.f59524a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            i1.s r2 = (p173i1.C5061s) r2
            i1.b r0 = r2.f59494M
            i1.b r1 = r1.f59524a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L15
            r2.f59494M = r1
            boolean r1 = r2.f59495Q
            if (r1 == 0) goto L15
            r2.t2()
        L15:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p173i1.r
            if (r1 != 0) goto L9
            goto L15
        L9:
            i1.r r3 = (p173i1.r) r3
            i1.b r3 = r3.f59524a
            i1.b r2 = r2.f59524a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L17
        L15:
            r2 = 0
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            i1.b r1 = r1.f59524a
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            r0 = 0
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerHoverIconModifierElement(icon="
            r0.<init>(r1)
            i1.b r2 = r2.f59524a
            r0.append(r2)
            java.lang.String r2 = ", overrideDescendants=false)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
