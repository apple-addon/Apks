package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/v;", "Lo1/Y;", "LV0/t;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v extends p291o1.Y<V0.C2553t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.f0 f18957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18960e;

    public v(float r1, V0.f0 r2, boolean r3, long r4, long r6) {
            r0 = this;
            r0.<init>()
            r0.f18956a = r1
            r0.f18957b = r2
            r0.f18958c = r3
            r0.f18959d = r4
            r0.f18960e = r6
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            V0.t r0 = new V0.t
            S0.u r1 = new S0.u
            r2 = 0
            r1.<init>(r3, r2)
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            V0.t r3 = (V0.C2553t) r3
            S0.u r0 = new S0.u
            r1 = 0
            r0.<init>(r2, r1)
            r3.f23297L = r0
            O0.i$c r2 = r3.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto L11
            goto L1e
        L11:
            r2 = 2
            o1.d0 r2 = p291o1.C5571k.e(r3, r2)
            o1.d0 r2 = r2.f66711U
            if (r2 == 0) goto L1e
            r3 = 1
            r2.g2(r0, r3)
        L1e:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L3e
        L3:
            boolean r0 = r5 instanceof S0.v
            if (r0 != 0) goto L8
            goto L3c
        L8:
            S0.v r5 = (S0.v) r5
            float r0 = r5.f18956a
            float r1 = r4.f18956a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L3c
        L15:
            V0.f0 r0 = r4.f18957b
            V0.f0 r1 = r5.f18957b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L3c
        L20:
            boolean r0 = r4.f18958c
            boolean r1 = r5.f18958c
            if (r0 == r1) goto L27
            goto L3c
        L27:
            long r0 = r4.f18959d
            long r2 = r5.f18959d
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L32
            goto L3c
        L32:
            long r0 = r4.f18960e
            long r4 = r5.f18960e
            boolean r4 = V0.C2558y.c(r0, r4)
            if (r4 != 0) goto L3e
        L3c:
            r4 = 0
            return r4
        L3e:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f18956a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            V0.f0 r2 = r4.f18957b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f18958c
            int r0 = F9.j.b(r2, r1, r0)
            int r2 = V0.C2558y.f23312j
            long r2 = r4.f18959d
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f18960e
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ShadowGraphicsLayerElement(elevation="
            r0.<init>(r1)
            float r1 = r4.f18956a
            java.lang.String r2 = ", shape="
            J3.C1358q.e(r1, r2, r0)
            V0.f0 r1 = r4.f18957b
            r0.append(r1)
            java.lang.String r1 = ", clip="
            r0.append(r1)
            boolean r1 = r4.f18958c
            r0.append(r1)
            java.lang.String r1 = ", ambientColor="
            r0.append(r1)
            long r1 = r4.f18959d
            java.lang.String r3 = ", spotColor="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f18960e
            java.lang.String r4 = V0.C2558y.i(r1)
            r0.append(r4)
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
