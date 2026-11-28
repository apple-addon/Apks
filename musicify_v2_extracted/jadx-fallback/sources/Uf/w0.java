package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w0<E> extends Uf.L<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient E f22900d;

    public w0(E r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f22900d = r1
            return
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            E r0 = r0.f22900d
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // Uf.L, Uf.C
    public final Uf.E<E> d() {
            r0 = this;
            E r0 = r0.f22900d
            Uf.l0 r0 = Uf.E.E(r0)
            return r0
    }

    @Override // Uf.C
    public final int e(int r1, java.lang.Object[] r2) {
            r0 = this;
            E r0 = r0.f22900d
            r2[r1] = r0
            int r1 = r1 + 1
            return r1
    }

    @Override // Uf.L, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            E r0 = r0.f22900d
            int r0 = r0.hashCode()
            return r0
    }

    @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Uf.z0 r0 = r0.r()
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
            Uf.P r0 = new Uf.P
            E r1 = r1.f22900d
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r2 = this;
            E r2 = r2.f22900d
            java.lang.String r2 = r2.toString()
            r0 = 2
            int r0 = A.c.c(r0, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 91
            r1.append(r0)
            r1.append(r2)
            r2 = 93
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
