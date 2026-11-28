package Je;

/* JADX INFO: renamed from: Je.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1518v extends Je.AbstractC1515s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object[] f9373j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Je.C1518v f9374k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object[] f9375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f9376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient java.lang.Object[] f9377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f9378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f9379h;

    static {
            r0 = 0
            java.lang.Object[] r5 = new java.lang.Object[r0]
            Je.C1518v.f9373j = r5
            Je.v r1 = new Je.v
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = r5
            r1.<init>(r2, r3, r4, r5, r6)
            Je.C1518v.f9374k = r1
            return
    }

    public C1518v(int r1, int r2, int r3, java.lang.Object[] r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.f9375d = r4
            r0.f9376e = r1
            r0.f9377f = r5
            r0.f9378g = r2
            r0.f9379h = r3
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r6) {
            r5 = this;
            if (r6 == 0) goto L31
            java.lang.Object[] r0 = r5.f9377f
            int r1 = r0.length
            if (r1 != 0) goto L8
            goto L31
        L8:
            int r1 = r6.hashCode()
            long r1 = (long) r1
            r3 = -862048943(0xffffffffcc9e2d51, double:NaN)
            long r1 = r1 * r3
            int r1 = (int) r1
            r2 = 15
            int r1 = java.lang.Integer.rotateLeft(r1, r2)
            long r1 = (long) r1
            r3 = 461845907(0x1b873593, double:2.281821963E-315)
            long r1 = r1 * r3
            int r1 = (int) r1
        L1e:
            int r2 = r5.f9378g
            r1 = r1 & r2
            r2 = r0[r1]
            if (r2 != 0) goto L26
            goto L31
        L26:
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L2e
            r5 = 1
            return r5
        L2e:
            int r1 = r1 + 1
            goto L1e
        L31:
            r5 = 0
            return r5
    }

    @Override // Je.AbstractC1511n
    public final void d(java.lang.Object[] r3) {
            r2 = this;
            r0 = 0
            int r1 = r2.f9379h
            java.lang.Object[] r2 = r2.f9375d
            java.lang.System.arraycopy(r2, r0, r3, r0, r1)
            return
    }

    @Override // Je.AbstractC1511n
    public final int e() {
            r0 = this;
            int r0 = r0.f9379h
            return r0
    }

    @Override // Je.AbstractC1511n
    public final int f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Je.AbstractC1511n
    public final Je.AbstractC1520x g() {
            r3 = this;
            Je.r r0 = r3.f9367b
            if (r0 != 0) goto L17
            Je.o r0 = Je.r.f9365b
            int r0 = r3.f9379h
            if (r0 != 0) goto Ld
            Je.u r0 = Je.C1517u.f9370e
            goto L15
        Ld:
            Je.u r1 = new Je.u
            java.lang.Object[] r2 = r3.f9375d
            r1.<init>(r0, r2)
            r0 = r1
        L15:
            r3.f9367b = r0
        L17:
            r3 = 0
            Je.o r3 = r0.r(r3)
            return r3
    }

    @Override // Je.AbstractC1515s, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            int r0 = r0.f9376e
            return r0
    }

    @Override // Je.AbstractC1511n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r3 = this;
            Je.r r0 = r3.f9367b
            if (r0 != 0) goto L17
            Je.o r0 = Je.r.f9365b
            int r0 = r3.f9379h
            if (r0 != 0) goto Ld
            Je.u r0 = Je.C1517u.f9370e
            goto L15
        Ld:
            Je.u r1 = new Je.u
            java.lang.Object[] r2 = r3.f9375d
            r1.<init>(r0, r2)
            r0 = r1
        L15:
            r3.f9367b = r0
        L17:
            r3 = 0
            Je.o r3 = r0.r(r3)
            return r3
    }

    @Override // Je.AbstractC1511n
    public final java.lang.Object[] n() {
            r0 = this;
            java.lang.Object[] r0 = r0.f9375d
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f9379h
            return r0
    }
}
