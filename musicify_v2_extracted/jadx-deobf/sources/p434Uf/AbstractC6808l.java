package p434Uf;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: Uf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6808l<K, V> extends AbstractC6794e<K, V> implements InterfaceC6823s0<K, V> {
    private static final long serialVersionUID = 7431625294878419160L;

    @Override // p434Uf.AbstractC6804j, p434Uf.InterfaceC6785Z
    /* JADX INFO: renamed from: a */
    public final Collection mo9138a() {
        return (Set) super.mo9138a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p434Uf.AbstractC6794e, p434Uf.InterfaceC6785Z
    public final Collection get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // p434Uf.AbstractC6794e
    /* JADX INFO: renamed from: l */
    public final Collection<V> mo9164l(K k10, Collection<V> collection) {
        return new AbstractC6794e.l(this, k10, (Set) collection);
    }
}
