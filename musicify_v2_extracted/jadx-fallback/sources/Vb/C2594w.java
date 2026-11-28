package Vb;

/* JADX INFO: renamed from: Vb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2594w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24066c;

    public C2594w(int r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f24064a = r1
            r0.f24065b = r2
            r0.f24066c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L20
        L3:
            boolean r0 = r3 instanceof Vb.C2594w
            if (r0 != 0) goto L8
            goto L1e
        L8:
            Vb.w r3 = (Vb.C2594w) r3
            int r0 = r3.f24064a
            int r1 = r2.f24064a
            if (r1 == r0) goto L11
            goto L1e
        L11:
            int r0 = r2.f24065b
            int r1 = r3.f24065b
            if (r0 == r1) goto L18
            goto L1e
        L18:
            boolean r2 = r2.f24066c
            boolean r3 = r3.f24066c
            if (r2 == r3) goto L20
        L1e:
            r2 = 0
            return r2
        L20:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f24064a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f24065b
            int r0 = I.W.a(r2, r0, r1)
            boolean r3 = r3.f24066c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StateIcon(iconRes="
            r0.<init>(r1)
            int r1 = r2.f24064a
            r0.append(r1)
            java.lang.String r1 = ", descriptionRes="
            r0.append(r1)
            int r1 = r2.f24065b
            r0.append(r1)
            java.lang.String r1 = ", isClickable="
            r0.append(r1)
            boolean r2 = r2.f24066c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
