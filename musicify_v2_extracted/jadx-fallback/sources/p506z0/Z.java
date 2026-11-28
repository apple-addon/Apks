package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements java.util.Iterator<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f85988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85991d;

    public Z(p506z0.l1 r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f85988a = r1
            r0.f85989b = r3
            r0.f85990c = r2
            int r2 = r1.f86074h
            r0.f85991d = r2
            boolean r0 = r1.f86073g
            if (r0 == 0) goto L14
            p506z0.n1.f()
        L14:
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f85990c
            int r1 = r1.f85989b
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            z0.l1 r0 = r4.f85988a
            int r1 = r0.f86074h
            int r2 = r4.f85991d
            if (r1 == r2) goto Lb
            p506z0.n1.f()
        Lb:
            int r1 = r4.f85990c
            int[] r3 = r0.f86067a
            int r3 = p506z0.n1.a(r1, r3)
            int r3 = r3 + r1
            r4.f85990c = r3
            z0.m1 r4 = new z0.m1
            r4.<init>(r0, r1, r2)
            return r4
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
