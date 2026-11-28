package p434Uf;

import com.apple.android.music.playback.util.PlayerConstants;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Uf.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6769I<K, V> extends AbstractC6810m<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e */
    public final transient C6811m0 f22982e;

    /* JADX INFO: renamed from: f */
    public final transient int f22983f;

    /* JADX INFO: renamed from: Uf.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends AbstractC6763C<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        public final AbstractC6769I<K, V> f22984b;

        public a(AbstractC6769I<K, V> abstractC6769I) {
            this.f22984b = abstractC6769I;
        }

        @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f22984b.m9198c(entry.getKey(), entry.getValue());
        }

        @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: r */
        public final AbstractC6837z0<Map.Entry<K, V>> iterator() {
            AbstractC6769I<K, V> abstractC6769I = this.f22984b;
            abstractC6769I.getClass();
            return new C6768H(abstractC6769I);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.f22984b.f22983f;
        }
    }

    /* JADX INFO: renamed from: Uf.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C6821r0.a<AbstractC6769I> f22985a = C6821r0.m9203a(AbstractC6769I.class, "map");

        /* JADX INFO: renamed from: b */
        public static final C6821r0.a<AbstractC6769I> f22986b = C6821r0.m9203a(AbstractC6769I.class, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);
    }

    public AbstractC6769I(C6811m0 c6811m0, int i10) {
        this.f22982e = c6811m0;
        this.f22983f = i10;
    }

    @Override // p434Uf.AbstractC6804j, p434Uf.InterfaceC6785Z
    /* JADX INFO: renamed from: a */
    public Collection mo9138a() {
        return (AbstractC6763C) super.mo9138a();
    }

    @Override // p434Uf.AbstractC6804j, p434Uf.InterfaceC6785Z
    /* JADX INFO: renamed from: b */
    public final Map mo9139b() {
        return this.f22982e;
    }

    @Override // p434Uf.InterfaceC6785Z
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: d */
    public final boolean mo9140d(Object obj) {
        return obj != null && super.mo9140d(obj);
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: e */
    public final Map<K, Collection<V>> mo9141e() {
        throw new AssertionError("should never be called");
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: f */
    public final Collection mo9142f() {
        return new a(this);
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: g */
    public final Set<K> mo9143g() {
        throw new AssertionError("unreachable");
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: h */
    public final Iterator mo9144h() {
        return new C6768H(this);
    }

    @Override // p434Uf.InterfaceC6785Z
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC6763C<V> get(K k10);

    @Override // p434Uf.AbstractC6804j, p434Uf.InterfaceC6785Z
    public final Set keySet() {
        return this.f22982e.keySet();
    }

    @Override // p434Uf.AbstractC6804j, p434Uf.InterfaceC6785Z
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p434Uf.InterfaceC6785Z
    public final int size() {
        return this.f22983f;
    }
}
