package Uf;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: Uf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2477c<K, V> extends AbstractC2479e<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Uf.AbstractC2479e, Uf.Z
    public final Collection get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // Uf.AbstractC2479e
    public final Collection<V> l(K k10, Collection<V> collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new AbstractC2479e.g(k10, list, null) : new AbstractC2479e.k(k10, list, null);
    }
}
