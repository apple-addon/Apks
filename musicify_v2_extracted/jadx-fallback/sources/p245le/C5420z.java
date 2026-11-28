package p245le;

/* JADX INFO: renamed from: le.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5420z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p245le.C5396a f64471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p206je.C5157d f64472b;

    public /* synthetic */ C5420z(p245le.C5396a r1, p206je.C5157d r2) {
            r0 = this;
            r0.<init>()
            r0.f64471a = r1
            r0.f64472b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p245le.C5420z
            r1 = 0
            if (r0 == 0) goto L1d
            le.z r4 = (p245le.C5420z) r4
            le.a r0 = r4.f64471a
            le.a r2 = r3.f64471a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L1d
            je.d r3 = r3.f64472b
            je.d r4 = r4.f64472b
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L1d
            r3 = 1
            return r3
        L1d:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            le.a r0 = r1.f64471a
            je.d r1 = r1.f64472b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            ne.l$a r0 = new ne.l$a
            r0.<init>(r3)
            java.lang.String r1 = "key"
            le.a r2 = r3.f64471a
            r0.a(r2, r1)
            je.d r3 = r3.f64472b
            java.lang.String r1 = "feature"
            r0.a(r3, r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
