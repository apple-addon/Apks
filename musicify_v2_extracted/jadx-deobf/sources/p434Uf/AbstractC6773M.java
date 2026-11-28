package p434Uf;

/* JADX INFO: renamed from: Uf.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6773M<E> extends AbstractC6772L<E> {

    /* JADX INFO: renamed from: Uf.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6765E<E> {
        public a() {
        }

        @Override // java.util.List
        public final E get(int i10) {
            return (E) AbstractC6773M.this.get(i10);
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return AbstractC6773M.this.mo9109q();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return AbstractC6773M.this.size();
        }
    }

    @Override // p434Uf.AbstractC6772L
    /* JADX INFO: renamed from: A */
    public final AbstractC6765E<E> mo9154A() {
        return new a();
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: e */
    public final int mo9105e(int i10, Object[] objArr) {
        return mo9104d().mo9105e(i10, objArr);
    }

    public abstract E get(int i10);

    @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final AbstractC6837z0<E> iterator() {
        return mo9104d().listIterator(0);
    }
}
