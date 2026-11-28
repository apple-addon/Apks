package Uf;

/* JADX INFO: renamed from: Uf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2488n<F, T> extends Uf.j0<F> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tf.e<F, ? extends T> f22837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uf.j0<T> f22838b;

    public C2488n(Tf.e<F, ? extends T> r1, Uf.j0<T> r2) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f22837a = r1
            r2.getClass()
            r0.f22838b = r2
            return
    }

    @Override // java.util.Comparator
    public final int compare(F r2, F r3) {
            r1 = this;
            Tf.e<F, ? extends T> r0 = r1.f22837a
            java.lang.Object r2 = r0.apply(r2)
            java.lang.Object r3 = r0.apply(r3)
            Uf.j0<T> r1 = r1.f22838b
            int r1 = r1.compare(r2, r3)
            return r1
    }

    @Override // java.util.Comparator
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Uf.C2488n
            r2 = 0
            if (r1 == 0) goto L20
            Uf.n r5 = (Uf.C2488n) r5
            Tf.e<F, ? extends T> r1 = r5.f22837a
            Tf.e<F, ? extends T> r3 = r4.f22837a
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L20
            Uf.j0<T> r4 = r4.f22838b
            Uf.j0<T> r5 = r5.f22838b
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L20
            return r0
        L20:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            Tf.e<F, ? extends T> r0 = r1.f22837a
            Uf.j0<T> r1 = r1.f22838b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            Uf.j0<T> r0 = r3.f22838b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            Tf.e<F, ? extends T> r3 = r3.f22837a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r1 = r0.length()
            int r1 = r1 + 13
            int r2 = r3.length()
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ".onResultOf("
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
