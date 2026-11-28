package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T> implements Tf.j<T>, java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<? extends Tf.j<? super T>> f21495a;

    public k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public k(java.util.List r1) {
            r0 = this;
            r0.<init>()
            r0.f21495a = r1
            return
    }

    @Override // Tf.j
    public final boolean apply(T r5) {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            java.util.List<? extends Tf.j<? super T>> r2 = r4.f21495a
            int r3 = r2.size()
            if (r1 >= r3) goto L1a
            java.lang.Object r2 = r2.get(r1)
            Tf.j r2 = (Tf.j) r2
            boolean r2 = r2.apply(r5)
            if (r2 != 0) goto L17
            return r0
        L17:
            int r1 = r1 + 1
            goto L2
        L1a:
            r4 = 1
            return r4
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Tf.k
            if (r0 == 0) goto Lf
            Tf.k r2 = (Tf.k) r2
            java.util.List<? extends Tf.j<? super T>> r1 = r1.f21495a
            java.util.List<? extends Tf.j<? super T>> r2 = r2.f21495a
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.util.List<? extends Tf.j<? super T>> r1 = r1.f21495a
            int r1 = r1.hashCode()
            r0 = 306654252(0x12472c2c, float:6.2847774E-28)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Predicates.and("
            r0.<init>(r1)
            java.util.List<? extends Tf.j<? super T>> r3 = r3.f21495a
            java.util.Iterator r3 = r3.iterator()
            r1 = 1
        Le:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r3.next()
            if (r1 != 0) goto L1f
            r1 = 44
            r0.append(r1)
        L1f:
            r0.append(r2)
            r1 = 0
            goto Le
        L24:
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
