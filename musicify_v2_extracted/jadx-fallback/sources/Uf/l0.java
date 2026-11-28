package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0<E> extends Uf.E<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uf.l0 f22820e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f22821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f22822d;

    static {
            Uf.l0 r0 = new Uf.l0
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            Uf.l0.f22820e = r0
            return
    }

    public l0(int r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f22821c = r2
            r0.f22822d = r1
            return
    }

    @Override // Uf.E, Uf.C
    public final int e(int r3, java.lang.Object[] r4) {
            r2 = this;
            java.lang.Object[] r0 = r2.f22821c
            r1 = 0
            int r2 = r2.f22822d
            java.lang.System.arraycopy(r0, r1, r4, r3, r2)
            int r3 = r3 + r2
            return r3
    }

    @Override // Uf.C
    public final java.lang.Object[] f() {
            r0 = this;
            java.lang.Object[] r0 = r0.f22821c
            return r0
    }

    @Override // Uf.C
    public final int g() {
            r0 = this;
            int r0 = r0.f22822d
            return r0
    }

    @Override // java.util.List
    public final E get(int r2) {
            r1 = this;
            int r0 = r1.f22822d
            F3.m.s(r2, r0)
            java.lang.Object[] r1 = r1.f22821c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f22822d
            return r0
    }
}
