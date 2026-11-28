package Uf;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: Uf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2486l<K, V> extends AbstractC2479e<K, V> implements s0<K, V> {
    private static final long serialVersionUID = 7431625294878419160L;

    @Override // Uf.AbstractC2484j, Uf.Z
    public final Collection a() {
        return (Set) super.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Uf.AbstractC2479e, Uf.Z
    public final Collection get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // Uf.AbstractC2479e
    public final Collection<V> l(K k10, Collection<V> collection) {
        return new AbstractC2479e.l(this, k10, (Set) collection);
    }
}
