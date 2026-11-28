package Uf;

/* JADX INFO: renamed from: Uf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2486l<K, V> extends Uf.AbstractC2479e<K, V> implements Uf.s0<K, V> {
    private static final long serialVersionUID = 7431625294878419160L;

    @Override // Uf.AbstractC2484j, Uf.Z
    public final java.util.Collection a() {
            r0 = this;
            java.util.Collection r0 = super.a()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    @Override // Uf.AbstractC2479e, Uf.Z
    public final java.util.Collection get(java.lang.Object r1) {
            r0 = this;
            java.util.Collection r0 = super.get(r1)
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    @Override // Uf.AbstractC2479e
    public final java.util.Collection<V> l(K r2, java.util.Collection<V> r3) {
            r1 = this;
            Uf.e$l r0 = new Uf.e$l
            java.util.Set r3 = (java.util.Set) r3
            r0.<init>(r1, r2, r3)
            return r0
    }
}
