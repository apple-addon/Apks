package Uf;

/* JADX INFO: renamed from: Uf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2494u<T> extends Uf.j0<T> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U3.d f22892a;

    public C2494u(U3.d r1) {
            r0 = this;
            r0.<init>()
            r0.f22892a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r1, T r2) {
            r0 = this;
            U3.d r0 = r0.f22892a
            int r0 = r0.compare(r1, r2)
            return r0
    }

    @Override // java.util.Comparator
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Uf.C2494u
            if (r0 == 0) goto L13
            Uf.u r2 = (Uf.C2494u) r2
            U3.d r1 = r1.f22892a
            U3.d r2 = r2.f22892a
            boolean r1 = r1.equals(r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            U3.d r0 = r0.f22892a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            U3.d r0 = r0.f22892a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
