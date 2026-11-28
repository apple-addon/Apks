package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends Uf.j0<java.lang.Comparable<?>> implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf.p0 f22856a = null;
    private static final long serialVersionUID = 0;

    static {
            Uf.p0 r0 = new Uf.p0
            r0.<init>()
            Uf.p0.f22856a = r0
            return
    }

    private java.lang.Object readResolve() {
            r0 = this;
            Uf.p0 r0 = Uf.p0.f22856a
            return r0
    }

    @Override // Uf.j0
    public final <S extends java.lang.Comparable<?>> Uf.j0<S> a() {
            r0 = this;
            Uf.h0 r0 = Uf.h0.f22792a
            return r0
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r1.getClass()
            if (r1 != r2) goto Lb
            r0 = 0
            return r0
        Lb:
            int r0 = r2.compareTo(r1)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Ordering.natural().reverse()"
            return r0
    }
}
