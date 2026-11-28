package Uf;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0<K, V> extends AbstractC2477c<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Tf.r<? extends List<V>> f22741g;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f22741g = (Tf.r) objectInputStream.readObject();
        k((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f22741g);
        objectOutputStream.writeObject(this.f22742e);
    }

    @Override // Uf.AbstractC2479e, Uf.AbstractC2484j
    public final Map<K, Collection<V>> e() {
        Map<K, Collection<V>> map = this.f22742e;
        if (map instanceof NavigableMap) {
            return new AbstractC2479e.C0239e(this, (NavigableMap) this.f22742e);
        }
        return map instanceof SortedMap ? new AbstractC2479e.h(this, (SortedMap) this.f22742e) : new AbstractC2479e.b(this.f22742e);
    }

    @Override // Uf.AbstractC2479e, Uf.AbstractC2484j
    public final Set<K> g() {
        Map<K, Collection<V>> map = this.f22742e;
        if (map instanceof NavigableMap) {
            return new AbstractC2479e.f(this, (NavigableMap) this.f22742e);
        }
        return map instanceof SortedMap ? new AbstractC2479e.i(this, (SortedMap) this.f22742e) : new AbstractC2479e.d(this.f22742e);
    }

    @Override // Uf.AbstractC2479e
    public final Collection i() {
        return this.f22741g.get();
    }
}
