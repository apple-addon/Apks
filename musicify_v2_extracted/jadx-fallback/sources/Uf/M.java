package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class M<E> extends Uf.L<E> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.E<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Uf.M f22708c;

        public a(Uf.M r1) {
                r0 = this;
                r0.f22708c = r1
                r0.<init>()
                return
        }

        @Override // java.util.List
        public final E get(int r1) {
                r0 = this;
                Uf.M r0 = r0.f22708c
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // Uf.C
        public final boolean q() {
                r0 = this;
                Uf.M r0 = r0.f22708c
                boolean r0 = r0.q()
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r0 = this;
                Uf.M r0 = r0.f22708c
                int r0 = r0.size()
                return r0
        }
    }

    @Override // Uf.L
    public final Uf.E<E> A() {
            r1 = this;
            Uf.M$a r0 = new Uf.M$a
            r0.<init>(r1)
            return r0
    }

    @Override // Uf.C
    public final int e(int r1, java.lang.Object[] r2) {
            r0 = this;
            Uf.E r0 = r0.d()
            int r0 = r0.e(r1, r2)
            return r0
    }

    public abstract E get(int r1);

    @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            Uf.z0 r0 = r0.r()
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
}
