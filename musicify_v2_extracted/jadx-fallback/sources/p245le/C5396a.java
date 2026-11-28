package p245le;

import ke.a.d;

/* JADX INFO: renamed from: le.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5396a<O extends ke.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p227ke.a f64383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ke.a.d f64384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f64385d;

    public C5396a(p227ke.a r1, ke.a.d r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f64383b = r1
            r0.f64384c = r2
            r0.f64385d = r3
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            int r1 = java.util.Arrays.hashCode(r1)
            r0.f64382a = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            r1 = 1
            if (r5 != r4) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof p245le.C5396a
            if (r2 != 0) goto Ld
            return r0
        Ld:
            le.a r5 = (p245le.C5396a) r5
            ke.a r2 = r4.f64383b
            ke.a r3 = r5.f64383b
            boolean r2 = p283ne.C5537l.a(r2, r3)
            if (r2 == 0) goto L2e
            ke.a$d r2 = r4.f64384c
            ke.a$d r3 = r5.f64384c
            boolean r2 = p283ne.C5537l.a(r2, r3)
            if (r2 == 0) goto L2e
            java.lang.String r4 = r4.f64385d
            java.lang.String r5 = r5.f64385d
            boolean r4 = p283ne.C5537l.a(r4, r5)
            if (r4 == 0) goto L2e
            return r1
        L2e:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f64382a
            return r0
    }
}
