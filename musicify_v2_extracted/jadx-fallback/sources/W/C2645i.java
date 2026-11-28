package W;

/* JADX INFO: renamed from: W.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/i;", "Lo1/Y;", "LW/j;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2645i extends p291o1.Y<W.C2647j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.C1250l0 f24513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.C1250l0 f24514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.C1250l0 f24515c;

    public C2645i(I.C1250l0 r1, I.C1250l0 r2, I.C1250l0 r3) {
            r0 = this;
            r0.<init>()
            r0.f24513a = r1
            r0.f24514b = r2
            r0.f24515c = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            W.j r0 = new W.j
            r0.<init>()
            I.l0 r1 = r2.f24513a
            r0.f24517L = r1
            I.l0 r1 = r2.f24514b
            r0.f24518M = r1
            I.l0 r2 = r2.f24515c
            r0.f24519Q = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            W.j r2 = (W.C2647j) r2
            I.l0 r0 = r1.f24513a
            r2.f24517L = r0
            I.l0 r0 = r1.f24514b
            r2.f24518M = r0
            I.l0 r1 = r1.f24515c
            r2.f24519Q = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof W.C2645i
            if (r0 != 0) goto L8
            goto L2a
        L8:
            W.i r3 = (W.C2645i) r3
            I.l0 r0 = r3.f24513a
            I.l0 r1 = r2.f24513a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            I.l0 r0 = r2.f24514b
            I.l0 r1 = r3.f24514b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            I.l0 r2 = r2.f24515c
            I.l0 r3 = r3.f24515c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            I.l0 r1 = r3.f24513a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            I.l0 r2 = r3.f24514b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            I.l0 r3 = r3.f24515c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LazyLayoutAnimateItemElement(fadeInSpec="
            r0.<init>(r1)
            I.l0 r1 = r2.f24513a
            r0.append(r1)
            java.lang.String r1 = ", placementSpec="
            r0.append(r1)
            I.l0 r1 = r2.f24514b
            r0.append(r1)
            java.lang.String r1 = ", fadeOutSpec="
            r0.append(r1)
            I.l0 r2 = r2.f24515c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
