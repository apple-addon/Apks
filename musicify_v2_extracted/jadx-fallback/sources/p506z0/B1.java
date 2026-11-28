package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B1 implements java.util.Iterator<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f85850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C6954a0 f85852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p426uj.AbstractC6315g f85853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85855f;

    public B1(p506z0.l1 r1, int r2, p506z0.C6954a0 r3, p426uj.AbstractC6315g r4) {
            r0 = this;
            r0.<init>()
            r0.f85850a = r1
            r0.f85851b = r2
            r0.f85852c = r3
            r0.f85853d = r4
            int r1 = r1.f86074h
            r0.f85854e = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            z0.a0 r0 = r2.f85852c
            java.util.ArrayList<java.lang.Object> r0 = r0.f85996a
            r1 = 0
            if (r0 == 0) goto L11
            int r2 = r2.f85855f
            int r0 = r0.size()
            if (r2 >= r0) goto L11
            r2 = 1
            return r2
        L11:
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r6 = this;
            z0.a0 r0 = r6.f85852c
            java.util.ArrayList<java.lang.Object> r0 = r0.f85996a
            if (r0 == 0) goto L11
            int r1 = r6.f85855f
            int r2 = r1 + 1
            r6.f85855f = r2
            java.lang.Object r0 = r0.get(r1)
            goto L12
        L11:
            r0 = 0
        L12:
            boolean r1 = r0 instanceof p506z0.C6953a
            z0.l1 r2 = r6.f85850a
            if (r1 == 0) goto L24
            z0.m1 r1 = new z0.m1
            z0.a r0 = (p506z0.C6953a) r0
            int r0 = r0.f85995a
            int r6 = r6.f85854e
            r1.<init>(r2, r0, r6)
            return r1
        L24:
            boolean r1 = r0 instanceof p506z0.C6954a0
            if (r1 == 0) goto L3d
            z0.C1 r1 = new z0.C1
            z0.a0 r0 = (p506z0.C6954a0) r0
            z0.b1 r3 = new z0.b1
            int r4 = r6.f85855f
            int r4 = r4 + (-1)
            uj.g r5 = r6.f85853d
            r3.<init>(r5, r4)
            int r6 = r6.f85851b
            r1.<init>(r2, r6, r0, r3)
            return r1
        L3d:
            java.lang.String r6 = "Unexpected group information structure"
            p506z0.C7003v.b(r6)
            ai.h r6 = new ai.h
            r6.<init>()
            throw r6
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
