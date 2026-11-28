package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0<T> extends Uf.j0<T> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.j0<? super T> f22858a;

    public q0(Uf.j0<? super T> r1) {
            r0 = this;
            r0.<init>()
            r0.f22858a = r1
            return
    }

    @Override // Uf.j0
    public final <S extends T> Uf.j0<S> a() {
            r0 = this;
            Uf.j0<? super T> r0 = r0.f22858a
            return r0
    }

    @Override // java.util.Comparator
    public final int compare(T r1, T r2) {
            r0 = this;
            Uf.j0<? super T> r0 = r0.f22858a
            int r0 = r0.compare(r2, r1)
            return r0
    }

    @Override // java.util.Comparator
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Uf.q0
            if (r0 == 0) goto L13
            Uf.q0 r2 = (Uf.q0) r2
            Uf.j0<? super T> r1 = r1.f22858a
            Uf.j0<? super T> r2 = r2.f22858a
            boolean r1 = r1.equals(r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Uf.j0<? super T> r0 = r0.f22858a
            int r0 = r0.hashCode()
            int r0 = -r0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            Uf.j0<? super T> r2 = r2.f22858a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r0 = r2.length()
            int r0 = r0 + 10
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r2 = ".reverse()"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
