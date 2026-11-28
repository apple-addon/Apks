package Uf;

/* JADX INFO: renamed from: Uf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2496w<T> extends Uf.j0<T> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Comparator<? super T>[] f22899a;

    public C2496w(Uf.C2488n r3, Uf.C2488n r4) {
            r2 = this;
            r2.<init>()
            r0 = 2
            java.util.Comparator[] r0 = new java.util.Comparator[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            r2.f22899a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r5, T r6) {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            java.util.Comparator<? super T>[] r2 = r4.f22899a
            int r3 = r2.length
            if (r1 >= r3) goto L13
            r2 = r2[r1]
            int r2 = r2.compare(r5, r6)
            if (r2 == 0) goto L10
            return r2
        L10:
            int r1 = r1 + 1
            goto L2
        L13:
            return r0
    }

    @Override // java.util.Comparator
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Uf.C2496w
            if (r0 == 0) goto L13
            Uf.w r2 = (Uf.C2496w) r2
            java.util.Comparator<? super T>[] r1 = r1.f22899a
            java.util.Comparator<? super T>[] r2 = r2.f22899a
            boolean r1 = java.util.Arrays.equals(r1, r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.Comparator<? super T>[] r0 = r0.f22899a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.util.Comparator<? super T>[] r2 = r2.f22899a
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0 = 19
            int r0 = A.c.c(r0, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "Ordering.compound("
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
