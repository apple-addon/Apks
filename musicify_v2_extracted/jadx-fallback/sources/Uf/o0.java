package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0<E> extends Uf.L<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object[] f22848j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Uf.o0<java.lang.Object> f22849k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object[] f22850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f22851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient java.lang.Object[] f22852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f22853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f22854h;

    static {
            r0 = 0
            java.lang.Object[] r5 = new java.lang.Object[r0]
            Uf.o0.f22848j = r5
            Uf.o0 r1 = new Uf.o0
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = r5
            r1.<init>(r2, r3, r4, r5, r6)
            Uf.o0.f22849k = r1
            return
    }

    public o0(int r1, int r2, int r3, java.lang.Object[] r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.f22850d = r4
            r0.f22851e = r1
            r0.f22852f = r5
            r0.f22853g = r2
            r0.f22854h = r3
            return
    }

    @Override // Uf.L
    public final Uf.E<E> A() {
            r1 = this;
            java.lang.Object[] r0 = r1.f22850d
            int r1 = r1.f22854h
            Uf.l0 r1 = Uf.E.s(r1, r0)
            return r1
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L20
            java.lang.Object[] r1 = r4.f22852f
            int r2 = r1.length
            if (r2 != 0) goto L9
            goto L20
        L9:
            int r2 = Bd.c.o(r5)
        Ld:
            int r3 = r4.f22853g
            r2 = r2 & r3
            r3 = r1[r2]
            if (r3 != 0) goto L15
            return r0
        L15:
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L1d
            r4 = 1
            return r4
        L1d:
            int r2 = r2 + 1
            goto Ld
        L20:
            return r0
    }

    @Override // Uf.C
    public final int e(int r3, java.lang.Object[] r4) {
            r2 = this;
            java.lang.Object[] r0 = r2.f22850d
            r1 = 0
            int r2 = r2.f22854h
            java.lang.System.arraycopy(r0, r1, r4, r3, r2)
            int r3 = r3 + r2
            return r3
    }

    @Override // Uf.C
    public final java.lang.Object[] f() {
            r0 = this;
            java.lang.Object[] r0 = r0.f22850d
            return r0
    }

    @Override // Uf.C
    public final int g() {
            r0 = this;
            int r0 = r0.f22854h
            return r0
    }

    @Override // Uf.L, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            int r0 = r0.f22851e
            return r0
    }

    @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Uf.z0 r0 = r0.r()
            return r0
    }

    @Override // Uf.C
    public final int n() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Uf.C
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Uf.C
    public final Uf.z0<E> r() {
            r1 = this;
            Uf.E r1 = r1.d()
            r0 = 0
            Uf.E$b r1 = r1.B(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f22854h
            return r0
    }
}
