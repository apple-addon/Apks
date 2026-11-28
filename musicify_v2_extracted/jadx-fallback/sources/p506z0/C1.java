package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1 implements N0.e, java.lang.Iterable<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f85857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C6954a0 f85859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C6958b1 f85860d;

    public C1(p506z0.l1 r1, int r2, p506z0.C6954a0 r3, p506z0.C6958b1 r4) {
            r0 = this;
            r0.<init>()
            r0.f85857a = r1
            r0.f85858b = r2
            r0.f85859c = r3
            r0.f85860d = r4
            r3.getClass()
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p506z0.C1
            if (r0 == 0) goto L22
            z0.C1 r3 = (p506z0.C1) r3
            int r0 = r3.f85858b
            int r1 = r2.f85858b
            if (r0 != r1) goto L22
            z0.l1 r0 = r3.f85857a
            z0.l1 r1 = r2.f85857a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L22
            z0.b1 r3 = r3.f85860d
            z0.b1 r2 = r2.f85860d
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L22
            r2 = 1
            return r2
        L22:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f85858b
            int r0 = r0 * 31
            z0.l1 r1 = r2.f85857a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.b1 r2 = r2.f85860d
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.Object> iterator() {
            r4 = this;
            z0.B1 r0 = new z0.B1
            z0.b1 r1 = r4.f85860d
            z0.l1 r2 = r4.f85857a
            int r3 = r4.f85858b
            z0.a0 r4 = r4.f85859c
            r0.<init>(r2, r3, r4, r1)
            return r0
    }
}
