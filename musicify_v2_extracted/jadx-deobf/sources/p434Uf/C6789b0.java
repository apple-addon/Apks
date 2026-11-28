package p434Uf;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: Uf.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6789b0<K, V> extends AbstractC6790c<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g */
    public transient InterfaceC6476r<? extends List<V>> f23033g;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f23033g = (InterfaceC6476r) objectInputStream.readObject();
        m9167k((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f23033g);
        objectOutputStream.writeObject(this.f23034e);
    }

    @Override // p434Uf.AbstractC6794e, p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: e */
    public final Map<K, Collection<V>> mo9141e() {
        Map<K, Collection<V>> map = this.f23034e;
        if (map instanceof NavigableMap) {
            return new AbstractC6794e.e(this, (NavigableMap) this.f23034e);
        }
        return map instanceof SortedMap ? new AbstractC6794e.h(this, (SortedMap) this.f23034e) : new AbstractC6794e.b(this.f23034e);
    }

    @Override // p434Uf.AbstractC6794e, p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: g */
    public final Set<K> mo9143g() {
        Map<K, Collection<V>> map = this.f23034e;
        if (map instanceof NavigableMap) {
            return new AbstractC6794e.f(this, (NavigableMap) this.f23034e);
        }
        return map instanceof SortedMap ? new AbstractC6794e.i(this, (SortedMap) this.f23034e) : new AbstractC6794e.d(this.f23034e);
    }

    @Override // p434Uf.AbstractC6794e
    /* JADX INFO: renamed from: i */
    public final Collection mo9092i() {
        return this.f23033g.get();
    }
}
