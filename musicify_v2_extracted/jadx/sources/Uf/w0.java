package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w0<E> extends L<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient E f22900d;

    public w0(E e10) {
        e10.getClass();
        this.f22900d = e10;
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f22900d.equals(obj);
    }

    @Override // Uf.L, Uf.C
    public final E<E> d() {
        return E.E(this.f22900d);
    }

    @Override // Uf.C
    public final int e(int i10, Object[] objArr) {
        objArr[i10] = this.f22900d;
        return i10 + 1;
    }

    @Override // Uf.L, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f22900d.hashCode();
    }

    @Override // Uf.C
    public final boolean q() {
        return false;
    }

    @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final z0<E> iterator() {
        return new P(this.f22900d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f22900d.toString();
        StringBuilder sb2 = new StringBuilder(A.c.c(2, string));
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
