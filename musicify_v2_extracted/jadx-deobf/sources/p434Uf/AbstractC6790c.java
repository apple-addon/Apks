package p434Uf;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: Uf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6790c<K, V> extends AbstractC6794e<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p434Uf.AbstractC6794e, p434Uf.InterfaceC6785Z
    public final Collection get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // p434Uf.AbstractC6794e
    /* JADX INFO: renamed from: l */
    public final Collection<V> mo9164l(K k10, Collection<V> collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new AbstractC6794e.g(k10, list, null) : new AbstractC6794e.k(k10, list, null);
    }
}
