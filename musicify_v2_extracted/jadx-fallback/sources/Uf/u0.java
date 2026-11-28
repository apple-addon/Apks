package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends Uf.v0.d<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Uf.L f22893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uf.L f22894b;

    public u0(Uf.L r1, Uf.L r2) {
            r0 = this;
            r0.f22893a = r1
            r0.f22894b = r2
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            Uf.L r0 = r1.f22893a
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L12
            Uf.L r1 = r1.f22894b
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(java.util.Collection<?> r2) {
            r1 = this;
            Uf.L r0 = r1.f22893a
            boolean r0 = r0.containsAll(r2)
            if (r0 == 0) goto L12
            Uf.L r1 = r1.f22894b
            boolean r1 = r1.containsAll(r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
            r1 = this;
            Uf.L r0 = r1.f22894b
            Uf.L r1 = r1.f22893a
            boolean r1 = java.util.Collections.disjoint(r0, r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r1 = this;
            Uf.t0 r0 = new Uf.t0
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r4 = this;
            Uf.L r0 = r4.f22893a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r0.next()
            Uf.L r3 = r4.f22894b
            boolean r2 = r3.contains(r2)
            if (r2 == 0) goto L7
            int r1 = r1 + 1
            goto L7
        L1c:
            return r1
    }
}
