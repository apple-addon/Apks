package p268mh;

/* JADX INFO: renamed from: mh.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lmh/s;", "Lo1/Y;", "Lmh/u;", "haze_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5521s extends p291o1.Y<p268mh.C5523u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p268mh.C5525w f65599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f65600b;

    public C5521s(p268mh.C5525w r2, float r3) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f65599a = r2
            r1.f65600b = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            mh.u r0 = new mh.u
            mh.w r1 = r2.f65599a
            float r2 = r2.f65600b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r6) {
            r5 = this;
            mh.u r6 = (p268mh.C5523u) r6
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "value"
            mh.w r1 = r5.f65599a
            kotlin.jvm.internal.l.g(r1, r0)
            mh.w r0 = r6.f65604Q
            M0.q<mh.g> r0 = r0.f65610a
            r0.getClass()
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            mh.g r2 = r6.f65602L
            boolean r0 = r0.contains(r2)
            java.lang.String r3 = "area"
            if (r0 == 0) goto L32
            mh.w r4 = r6.f65604Q
            r4.getClass()
            kotlin.jvm.internal.l.g(r2, r3)
            M0.q<mh.g> r4 = r4.f65610a
            r4.remove(r2)
        L32:
            r6.f65604Q = r1
            if (r0 == 0) goto L3e
            kotlin.jvm.internal.l.g(r2, r3)
            M0.q<mh.g> r0 = r1.f65610a
            r0.add(r2)
        L3e:
            float r5 = r5.f65600b
            r6.f65603M = r5
            z0.z0 r6 = r2.f65556c
            r6.o(r5)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p268mh.C5521s
            if (r0 != 0) goto L8
            goto L1f
        L8:
            mh.s r3 = (p268mh.C5521s) r3
            mh.w r0 = r3.f65599a
            mh.w r1 = r2.f65599a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            float r2 = r2.f65600b
            float r3 = r3.f65600b
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            mh.w r0 = r2.f65599a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            float r2 = r2.f65600b
            int r2 = F9.g.b(r2, r0, r1)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HazeSourceElement(state="
            r0.<init>(r1)
            mh.w r1 = r2.f65599a
            r0.append(r1)
            java.lang.String r1 = ", zIndex="
            r0.append(r1)
            float r2 = r2.f65600b
            r0.append(r2)
            java.lang.String r2 = ", key=null)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
