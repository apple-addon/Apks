package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<E> extends p042bi.AbstractC3139c<E> implements java.util.List, java.util.Collection, p328pi.a {
    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.indexOf(r1)
            r1 = -1
            if (r0 == r1) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean containsAll(java.util.Collection<?> r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            return r1
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L15
            r2 = 0
            return r2
        L27:
            return r1
    }

    public abstract D0.c e(int r1, java.lang.Object r2);

    public abstract D0.c f(java.lang.Object r1);

    public D0.c g(java.util.Collection<? extends E> r1) {
            r0 = this;
            D0.h r0 = r0.q()
            r0.addAll(r1)
            D0.c r0 = r0.f()
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.ListIterator<E> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r1 = r1.listIterator(r0)
            return r1
    }

    public abstract D0.h q();

    public abstract D0.c s(D0.b r1);

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.List subList(int r2, int r3) {
            r1 = this;
            C0.a r0 = new C0.a
            r0.<init>(r1, r2, r3)
            return r0
    }

    public abstract D0.c u(int r1);

    public abstract D0.c y(int r1, java.lang.Object r2);
}
