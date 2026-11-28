package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class M<E> extends L<E> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends E<E> {
        public a() {
        }

        @Override // java.util.List
        public final E get(int i10) {
            return (E) M.this.get(i10);
        }

        @Override // Uf.C
        public final boolean q() {
            return M.this.q();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return M.this.size();
        }
    }

    @Override // Uf.L
    public final E<E> A() {
        return new a();
    }

    @Override // Uf.C
    public final int e(int i10, Object[] objArr) {
        return d().e(i10, objArr);
    }

    public abstract E get(int i10);

    @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final z0<E> iterator() {
        return d().listIterator(0);
    }
}
