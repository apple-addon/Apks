package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.util.List r4 = (java.util.List) r4
            java.util.List r5 = (java.util.List) r5
            U3.o r3 = new U3.o
            r0 = 0
            r3.<init>(r0)
            java.lang.Object r3 = java.util.Collections.max(r4, r3)
            U3.n$h r3 = (U3.n.h) r3
            U3.o r0 = new U3.o
            r1 = 0
            r0.<init>(r1)
            java.lang.Object r0 = java.util.Collections.max(r5, r0)
            U3.n$h r0 = (U3.n.h) r0
            int r3 = U3.n.h.g(r3, r0)
            Uf.v r3 = Uf.AbstractC2495v.a.f(r3)
            U3.p r0 = new U3.p
            r0.<init>()
            java.lang.Object r0 = java.util.Collections.max(r4, r0)
            U3.n$h r0 = (U3.n.h) r0
            U3.p r1 = new U3.p
            r1.<init>()
            java.lang.Object r1 = java.util.Collections.max(r5, r1)
            U3.n$h r1 = (U3.n.h) r1
            U3.p r2 = new U3.p
            r2.<init>()
            Uf.v r3 = r3.b(r0, r1, r2)
            int r4 = r4.size()
            int r5 = r5.size()
            Uf.v r3 = r3.a(r4, r5)
            int r3 = r3.e()
            return r3
    }
}
