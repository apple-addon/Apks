package Uf;

/* JADX INFO: renamed from: Uf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2477c<K, V> extends Uf.AbstractC2479e<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    @Override // Uf.AbstractC2479e, Uf.Z
    public final java.util.Collection get(java.lang.Object r1) {
            r0 = this;
            java.util.Collection r0 = super.get(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // Uf.AbstractC2479e
    public final java.util.Collection<V> l(K r3, java.util.Collection<V> r4) {
            r2 = this;
            java.util.List r4 = (java.util.List) r4
            boolean r0 = r4 instanceof java.util.RandomAccess
            r1 = 0
            if (r0 == 0) goto Ld
            Uf.e$g r0 = new Uf.e$g
            r0.<init>(r2, r3, r4, r1)
            return r0
        Ld:
            Uf.e$k r0 = new Uf.e$k
            r0.<init>(r2, r3, r4, r1)
            return r0
    }
}
